package com.m.a.hotel.service;

import com.m.a.hotel.entity.Invoice;
import com.m.a.hotel.entity.Reservation;
import com.m.a.hotel.dao.InvoiceDao;
import com.m.a.hotel.dao.ReservationDao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceDao invoiceDao;
    private final ReservationDao reservationDao;

    public List<Invoice> getAllInvoices() {
        return invoiceDao.findAll();
    }

    public Invoice generateInvoice(Long reservationId) {
        Reservation reservation = reservationDao.findById(reservationId)
                .orElseThrow(() -> new IllegalStateException("Reserva no encontrada"));

        Invoice invoice = Invoice.builder()
                .issueDate(LocalDate.now())
                .reservation(reservation)
                .amount(reservation.getTotalPrice())
                .status("PENDIENTE")
                .build();

        return invoiceDao.save(invoice);
    }

    public List<Invoice> getInvoicesByGuest(Long guestId) {
        return invoiceDao.findByReservationGuestId(guestId);
    }

    public Invoice markAsPaid(Long invoiceId) {
        Invoice invoice = invoiceDao.findById(invoiceId)
                .orElseThrow(() -> new IllegalStateException("Factura no encontrada"));

        invoice.setStatus("PAGADO");
        return invoiceDao.save(invoice);
    }
}
