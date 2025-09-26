package com.m.a.hotel.service;

import com.m.a.hotel.controller.NotificationController;
import com.m.a.hotel.model.Guest;
import com.m.a.hotel.model.Reservation;
import com.m.a.hotel.model.Room;
import com.m.a.hotel.repository.GuestRepository;
import com.m.a.hotel.repository.ReservationRepository;
import com.m.a.hotel.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final RoomRepository roomRepository;
    private final GuestRepository guestRepository;

    private final NotificationController notificationController;

    private final ReservationRepository reservationRepository;

    private final InvoiceService invoiceService;

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation saveReservation(Reservation reservation) {
        List<Reservation> conflicts = reservationRepository.findConflictingReservations(
                reservation.getRoom().getId(),
                reservation.getCheckInDate(),
                reservation.getCheckOutDate()
        );

        if (!reservation.getCheckOutDate().isAfter(reservation.getCheckInDate())) {
            throw new IllegalStateException("La fecha de salida debe ser posterior a la de entrada.");
        }


        Room room = roomRepository.findById(reservation.getRoom().getId())
                .orElseThrow(() -> new IllegalStateException("Habitación no encontrada"));

        Guest guest = guestRepository.findById(reservation.getGuest().getId())
                .orElseThrow(() -> new IllegalStateException("Huésped no encontrado"));

        conflicts.removeIf(r -> "FINALIZADA".equals(r.getStatus()));

        reservation.setRoom(room);
        reservation.setGuest(guest);

        if (!conflicts.isEmpty()) {
            throw new IllegalStateException("La habitación ya está reservada en ese rango de fechas.");
        }

        long nights = ChronoUnit.DAYS.between(
                reservation.getCheckInDate(),
                reservation.getCheckOutDate()
        );
        double pricePerNight = reservation.getRoom().getPrice();
        reservation.setTotalPrice(nights * pricePerNight);

        reservation.setStatus("PENDIENTE");

        return reservationRepository.save(reservation);
    }

    public Reservation checkIn(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalStateException("Reserva no encontrada"));

        if (LocalDate.now().isBefore(reservation.getCheckInDate())) {
            throw new IllegalStateException("No se puede hacer check-in antes de la fecha prevista.");
        }

        if (!"PENDIENTE".equals(reservation.getStatus())) {
            throw new IllegalStateException("Solo se puede hacer check-in de reservas pendientes.");
        }

        reservation.setStatus("ACTIVA");
        reservation.setActualCheckInDate(LocalDate.now());
        notificationController.sendCheckInNotification(reservationId);
        return reservationRepository.save(reservation);
    }

    public Reservation checkOut(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalStateException("Reserva no encontrada"));

        if (!"ACTIVA".equals(reservation.getStatus())) {
            throw new IllegalStateException("Solo se puede hacer check-out de reservas activas.");
        }

        reservation.setStatus("FINALIZADA");
        reservation.setActualCheckOutDate(LocalDate.now());

        invoiceService.generateInvoice(reservationId);
        notificationController.sendCheckOutNotification(reservationId);
        return reservationRepository.save(reservation);
    }

    public Reservation updatePlannedCheckInDate(Long reservationId, LocalDate newDate) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalStateException("Reserva no encontrada"));

        if (!"PENDIENTE".equals(reservation.getStatus())) {
            throw new IllegalStateException("Solo se puede modificar la fecha planificada de reservas pendientes.");
        }

        if (!reservation.getCheckOutDate().isAfter(newDate)) {
            throw new IllegalStateException("La fecha de entrada debe ser anterior a la de salida.");
        }

        reservation.setCheckInDate(newDate);

        long nights = ChronoUnit.DAYS.between(
                reservation.getActualCheckInDate(),
                newDate
        );
        reservation.setTotalPrice(nights * reservation.getRoom().getPrice());

        return reservationRepository.save(reservation);
    }

    public Reservation updatePlannedCheckOutDate(Long reservationId, LocalDate newDate) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalStateException("Reserva no encontrada"));

        if (!"PENDIENTE".equals(reservation.getStatus())) {
            throw new IllegalStateException("Solo se puede modificar la fecha planificada de reservas pendientes.");
        }

        if (!newDate.isAfter(reservation.getCheckInDate())) {
            throw new IllegalStateException("La fecha de salida debe ser posterior a la de entrada.");
        }

        reservation.setCheckOutDate(newDate);

        long nights = ChronoUnit.DAYS.between(reservation.getCheckInDate(), newDate);
        reservation.setTotalPrice(nights * reservation.getRoom().getPrice());

        return reservationRepository.save(reservation);
    }

    public Reservation updateActualCheckInDate(Long reservationId, LocalDate newDate) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalStateException("Reserva no encontrada"));

        if (!"ACTIVA".equals(reservation.getStatus())) {
            throw new IllegalStateException("Solo se puede modificar el check-in de reservas activas.");
        }

        reservation.setActualCheckInDate(newDate);

        long nights = ChronoUnit.DAYS.between(
                reservation.getActualCheckInDate(),
                newDate
        );
        reservation.setTotalPrice(nights * reservation.getRoom().getPrice());

        return reservationRepository.save(reservation);
    }

    public Reservation updateActualCheckOutDate(Long reservationId, LocalDate newDate) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalStateException("Reserva no encontrada"));

        if (!"FINALIZADA".equals(reservation.getStatus())) {
            throw new IllegalStateException("Solo se puede modificar el check-out de reservas finalizadas.");
        }

        reservation.setActualCheckOutDate(newDate);

        long nights = ChronoUnit.DAYS.between(
                reservation.getActualCheckInDate(),
                newDate
        );
        reservation.setTotalPrice(nights * reservation.getRoom().getPrice());

        return reservationRepository.save(reservation);
    }

}
