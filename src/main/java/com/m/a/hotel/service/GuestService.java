package com.m.a.hotel.service;

import com.m.a.hotel.entity.Guest;
import com.m.a.hotel.dao.GuestDao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GuestService {

    private final GuestDao guestDao;

    public List<Guest> getAllGuests() {
        return guestDao.findAll();
    }

    public Guest saveGuest(Guest guest) {
        if (guestDao.existsByDocumentNumber(guest.getDocumentNumber())) {
            throw new IllegalStateException("Ya existe un huésped con ese documento.");
        }
        return guestDao.save(guest);
    }

    public Guest getGuestById(Long id) {
        return guestDao.findById(id)
                .orElseThrow(() -> new IllegalStateException("Huésped no encontrado."));
    }

    public void deleteGuest(Long id) {
        guestDao.deleteById(id);
    }
}
