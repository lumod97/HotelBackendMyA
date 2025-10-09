package com.m.a.hotel.controller;

import com.m.a.hotel.entity.Reservation;
import com.m.a.hotel.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping
    public List<Reservation> getReservations() {
        return reservationService.getAllReservations();
    }

    @PostMapping
    public Reservation createReservation(@Valid @RequestBody Reservation reservation) {
        return reservationService.saveReservation(reservation);
    }

    @PutMapping("/checkin/{id}")
    public Reservation checkIn(@PathVariable Long id) {
        return reservationService.checkIn(id);
    }

    @PutMapping("/checkout/{id}")
    public Reservation checkOut(@PathVariable Long id) {
        return reservationService.checkOut(id);
    }

    @PutMapping("/planned-checkin/{id}")
    public Reservation updatePlannedCheckInDate(@PathVariable Long id, @RequestBody String newDateStr) {
        LocalDate newDate = LocalDate.parse(newDateStr);
        return reservationService.updatePlannedCheckInDate(id, newDate);
    }

    @PutMapping("/planned-checkout/{id}")
    public Reservation updatePlannedCheckOutDate(@PathVariable Long id, @RequestBody String newDateStr) {
        LocalDate newDate = LocalDate.parse(newDateStr);
        return reservationService.updatePlannedCheckOutDate(id, newDate);
    }

    @PutMapping("/actual-checkin/{id}")
    public Reservation updateActualCheckInDate(@PathVariable Long id, @RequestBody String newDateStr) {
        LocalDate newDate = LocalDate.parse(newDateStr);
        return reservationService.updateActualCheckInDate(id, newDate);
    }

    @PutMapping("/actual-checkout/{id}")
    public Reservation updateActualCheckOutDate(@PathVariable Long id, @RequestBody String newDateStr) {
        LocalDate newDate = LocalDate.parse(newDateStr);
        return reservationService.updateActualCheckOutDate(id, newDate);
    }

}
