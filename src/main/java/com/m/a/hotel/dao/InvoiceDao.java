package com.m.a.hotel.dao;

import com.m.a.hotel.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceDao extends JpaRepository<Invoice, Long> {
    List<Invoice> findByReservationGuestId(Long guestId);
}
