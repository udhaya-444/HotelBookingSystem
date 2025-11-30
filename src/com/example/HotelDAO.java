package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HotelDAO {

    public Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel_db",
                    "root",
                    "101719"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Insert Booking
    public void addBooking(String name, int roomNo) {
        String sql = "INSERT INTO bookings (guest_name, room_no, checkin_date) VALUES (?, ?, NOW())";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, roomNo);

            ps.executeUpdate();
            System.out.println("Booking Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View all bookings
    public List<HotelBooking> getAllBookings() {
        List<HotelBooking> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                HotelBooking b = new HotelBooking();
                b.setId(rs.getInt("id"));
                b.setGuestName(rs.getString("guest_name"));
                b.setRoomNo(rs.getInt("room_no"));
                b.setCheckinDate(rs.getString("checkin_date"));
                b.setCheckoutDate(rs.getString("checkout_date"));
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update checkout time
    public void updateCheckout(int id) {
        String sql = "UPDATE bookings SET checkout_date = NOW() WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Checkout time updated!");
            else
                System.out.println("Invalid ID!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete booking
    public void deleteBooking(int id) {
        String sql = "DELETE FROM bookings WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Booking Deleted!");
            else
                System.out.println("Invalid ID!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search booking by ID
    public HotelBooking getBookingById(int id) {
        String sql = "SELECT * FROM bookings WHERE id = ?";
        HotelBooking b = null;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                b = new HotelBooking();
                b.setId(rs.getInt("id"));
                b.setGuestName(rs.getString("guest_name"));
                b.setRoomNo(rs.getInt("room_no"));
                b.setCheckinDate(rs.getString("checkin_date"));
                b.setCheckoutDate(rs.getString("checkout_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return b;
    }
}
