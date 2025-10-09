package com.m.a.hotel.service;

import com.m.a.hotel.entity.Room;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class RoomServiceTest {

    @Autowired
    private RoomService roomService;

    @Test
    public void testGetAllRooms() {
        List<Room> rooms = roomService.getAllRooms();
        assertNotNull(rooms);
    }
}
