package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.SlotNotFoundException;
import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.ParkingSlot;

// DAO implementation class — performs JDBC CRUD operations

public class ParkingSlotDaoImpl implements ParkingSlotDao {

    // CREATE — reserve parking slot
    @Override
    public void save(ParkingSlot slot) {

        String sql = "INSERT INTO parking_slot VALUES (?,?,?,?,?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, slot.getSlotId());
            pst.setString(2, slot.getVehicleNumber());
            pst.setString(3, slot.getVehicleType());
            pst.setString(4, slot.getEntryTime());
            pst.setString(5, slot.getExitTime());
            pst.setString(6, slot.getStatus());

            pst.executeUpdate();
            System.out.println("Parking slot reserved");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ — fetch all slots
    @Override
    public List<ParkingSlot> findAll() {

        List<ParkingSlot> list = new ArrayList<>();
        String sql = "SELECT * FROM parking_slot";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                list.add(new ParkingSlot(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // READ BY ID
    @Override
    public ParkingSlot findById(int slotId)
            throws SlotNotFoundException {

        String sql = "SELECT * FROM parking_slot WHERE slot_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, slotId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new ParkingSlot(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                );
            } else {
                throw new SlotNotFoundException(
                        "Slot not found: " + slotId);
            }

        } catch (SQLException e) {
            throw new SlotNotFoundException(e.getMessage());
        }
    }

    // UPDATE — update slot details
    @Override
    public void update(ParkingSlot slot)
            throws SlotNotFoundException {

        String sql =
          "UPDATE parking_slot SET vehicle_number=?, vehicle_type=?, entry_time=?, exit_time=?, status=? WHERE slot_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, slot.getVehicleNumber());
            pst.setString(2, slot.getVehicleType());
            pst.setString(3, slot.getEntryTime());
            pst.setString(4, slot.getExitTime());
            pst.setString(5, slot.getStatus());
            pst.setInt(6, slot.getSlotId());

            int rows = pst.executeUpdate();
            if (rows == 0) {
                throw new SlotNotFoundException("Update failed");
            }

            System.out.println("Parking slot updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE — free parking slot
    @Override
    public void deleteById(int slotId)
            throws SlotNotFoundException {

        String sql = "DELETE FROM parking_slot WHERE slot_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, slotId);
            int rows = pst.executeUpdate();

            if (rows == 0) {
                throw new SlotNotFoundException("Delete failed");
            }

            System.out.println("Parking slot removed");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	
}