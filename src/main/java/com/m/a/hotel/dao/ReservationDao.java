package com.m.a.hotel.dao;

import com.m.a.hotel.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationDao extends JpaRepository<Reservation, Long> {
    List<Reservation> findByRoomId(Long roomId);

    @Query("""
    SELECT r FROM Reservation r
    WHERE r.room.id = :roomId
    AND r.checkOutDate > :checkInDate
    AND r.checkInDate < :checkOutDate
""")
    List<Reservation> findConflictingReservations(
            @Param("roomId") Long roomId,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate
    );

}
