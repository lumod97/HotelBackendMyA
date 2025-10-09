package com.m.a.hotel.controller;

import com.m.a.hotel.entity.Invoice;
import com.m.a.hotel.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;

    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    @PostMapping("/generate/{reservationId}")
    public Invoice generateInvoice(@PathVariable Long reservationId) {
        return invoiceService.generateInvoice(reservationId);
    }

    @GetMapping("/guest/{guestId}")
    public List<Invoice> getInvoicesByGuest(@PathVariable Long guestId) {
        return invoiceService.getInvoicesByGuest(guestId);
    }

    @PutMapping("/pay/{invoiceId}")
    public Invoice markAsPaid(@PathVariable Long invoiceId) {
        return invoiceService.markAsPaid(invoiceId);
    }
}
