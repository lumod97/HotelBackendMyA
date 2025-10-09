package com.m.a.hotel.service;

import com.m.a.hotel.entity.Room;
import com.m.a.hotel.dao.RoomDao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomDao roomDao;

    public List<Room> getAllRooms() {
        return roomDao.findAll();
    }

    public Room saveRoom(Room room) {
        return roomDao.save(room);
    }
}
