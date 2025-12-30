package com.codegnan.controller;

import com.codegnan.model.ParkingSlot;
import com.codegnan.service.ParkingSlotService;
import com.codegnan.service.ParkingSlotServiceImpl;

public class ParkingSlotApp {

    public static void main(String[] args) {

        ParkingSlotService service =
                new ParkingSlotServiceImpl();

        // CREATE — reserve slots
        service.reserveSlot(new ParkingSlot(
                1, "TS09AB1234", "Car",
                "10:00", "14:00", "Booked"));

        service.reserveSlot(new ParkingSlot(
                2, "TS10XY5678", "Bike",
                "11:00", "13:00", "Booked"));

        // READ
        System.out.println(service.getAllSlots());

        // UPDATE
        try {
            service.updateSlot(new ParkingSlot(
                    1, "TS09AB1234", "Car",
                    "10:00", "15:00", "Booked"));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // DELETE
        try {
            service.deleteSlot(2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}