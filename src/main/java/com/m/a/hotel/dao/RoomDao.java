package com.m.a.hotel.dao;

import com.m.a.hotel.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomDao extends JpaRepository<Room, Long> {
    List<Room> findByAvailableTrue();
}
