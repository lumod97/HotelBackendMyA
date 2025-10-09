package com.m.a.hotel.dao;

import com.m.a.hotel.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GuestDao extends JpaRepository<Guest, Long> {
    boolean existsByDocumentNumber(String documentNumber);
}
