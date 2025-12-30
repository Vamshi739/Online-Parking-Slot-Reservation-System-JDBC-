package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.SlotNotFoundException;
import com.codegnan.model.ParkingSlot;

// Service interface — business logic layer

public interface ParkingSlotService {

    void reserveSlot(ParkingSlot slot);

    List<ParkingSlot> getAllSlots();

    ParkingSlot getSlotById(int slotId)
            throws SlotNotFoundException;

    void updateSlot(ParkingSlot slot)
            throws SlotNotFoundException;

    void deleteSlot(int slotId)
            throws SlotNotFoundException;
}