package com.m.a.hotel.service;

import com.m.a.hotel.model.Guest;
import com.m.a.hotel.repository.GuestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GuestService {

    private final GuestRepository guestRepository;

    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }

    public Guest saveGuest(Guest guest) {
        if (guestRepository.existsByDocumentNumber(guest.getDocumentNumber())) {
            throw new IllegalStateException("Ya existe un huésped con ese documento.");
        }
        return guestRepository.save(guest);
    }

    public Guest getGuestById(Long id) {
        return guestRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Huésped no encontrado."));
    }

    public void deleteGuest(Long id) {
        guestRepository.deleteById(id);
    }
}
