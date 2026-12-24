package com.lluisbauza.calypso.service;

import com.lluisbauza.calypso.enums.SlotAvailability;
import com.lluisbauza.calypso.exception.SlotNotFoundException;
import com.lluisbauza.calypso.model.Reservation;
import com.lluisbauza.calypso.model.Slot;
import com.lluisbauza.calypso.repository.SlotRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SlotService {

    private final SlotRepository slotRepository;

    public SlotService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    public Slot findById(Long id) {
        return slotRepository.findById(id)
                .orElseThrow(() -> new SlotNotFoundException("Slot not found"));
    }
    public List<Slot> findAvailableSlotsByBoatIdAndDate(Long boatId, LocalDate date) {
        return slotRepository.findAvailableSlotsByBoatIdAndDate(boatId, date);
    }

    public List<LocalDate> findAllAvailableDates() {
        return slotRepository.findAllAvailableDates(LocalDate.now());
    }

    public Slot updateSlotBookedById(Long slotId) {

        var slot = findById(slotId);
        slot.setAvailability(SlotAvailability.BOOKED);
        return slotRepository.save(slot);

    }

}
