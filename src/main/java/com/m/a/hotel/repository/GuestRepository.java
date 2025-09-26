package com.m.a.hotel.repository;

import com.m.a.hotel.model.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
    boolean existsByDocumentNumber(String documentNumber);
}
