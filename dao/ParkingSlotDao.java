package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.SlotNotFoundException;
import com.codegnan.model.ParkingSlot;

public interface ParkingSlotDao {
	public void save(ParkingSlot slot);
	public List<ParkingSlot> findAll();
	public ParkingSlot findById(int slotId) throws SlotNotFoundException;
	public void update(ParkingSlot slot)throws SlotNotFoundException;
	void deleteById(int id) throws SlotNotFoundException;

}
