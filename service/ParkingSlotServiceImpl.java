package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.ParkingSlotDao;
import com.codegnan.dao.ParkingSlotDaoImpl;
import com.codegnan.exceptions.SlotNotFoundException;
import com.codegnan.model.ParkingSlot;

// Service implementation — acts as middle layer

public class ParkingSlotServiceImpl
        implements ParkingSlotService {

    private ParkingSlotDao dao = new ParkingSlotDaoImpl();

    @Override
    public void reserveSlot(ParkingSlot slot) {
        dao.save(slot);
    }

    @Override
    public List<ParkingSlot> getAllSlots() {
        return dao.findAll();
    }

    @Override
    public ParkingSlot getSlotById(int slotId)
            throws SlotNotFoundException {
        return dao.findById(slotId);
    }

    @Override
    public void updateSlot(ParkingSlot slot)
            throws SlotNotFoundException {
        dao.update(slot);
    }

    @Override
    public void deleteSlot(int slotId)
            throws SlotNotFoundException {
        dao.deleteById(slotId);
    }
}