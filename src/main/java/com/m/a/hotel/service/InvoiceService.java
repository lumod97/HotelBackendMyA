package com.m.a.hotel.service;

import com.m.a.hotel.model.Invoice;
import com.m.a.hotel.model.Reservation;
import com.m.a.hotel.repository.InvoiceRepository;
import com.m.a.hotel.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final ReservationRepository reservationRepository;

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public Invoice generateInvoice(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalStateException("Reserva no encontrada"));

        Invoice invoice = Invoice.builder()
                .issueDate(LocalDate.now())
                .reservation(reservation)
                .amount(reservation.getTotalPrice())
                .status("PENDIENTE")
                .build();

        return invoiceRepository.save(invoice);
    }

    public List<Invoice> getInvoicesByGuest(Long guestId) {
        return invoiceRepository.findByReservationGuestId(guestId);
    }

    public Invoice markAsPaid(Long invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new IllegalStateException("Factura no encontrada"));

        invoice.setStatus("PAGADO");
        return invoiceRepository.save(invoice);
    }
}
