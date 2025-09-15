
package com.dao;

import com.model.Booking;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public boolean createBooking(Booking b) {
        String sql = "INSERT INTO booking(customer_id, car_id, start_date, end_date, total_price, status) VALUES(?,?,?,?,?,?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, b.getCustomerId());
            ps.setInt(2, b.getCarId());
            ps.setDate(3, Date.valueOf(b.getStartDate()));
            ps.setDate(4, Date.valueOf(b.getEndDate()));
            ps.setDouble(5, b.getTotalPrice());
            ps.setString(6, b.getStatus());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) b.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean cancelBooking(int bookingId) {
        String sql = "UPDATE booking SET status='CANCELLED' WHERE id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Booking> getBookingsByCustomer(int customerId) {
        String sql = "SELECT * FROM booking WHERE customer_id=? ORDER BY id DESC";
        List<Booking> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean isCarAvailableBetween(int carId, LocalDate start, LocalDate end) {
        String sql = "SELECT 1 FROM booking WHERE car_id=? AND status='BOOKED' AND NOT (end_date < ? OR start_date > ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, carId);
            ps.setDate(2, Date.valueOf(start));
            ps.setDate(3, Date.valueOf(end));
            try (ResultSet rs = ps.executeQuery()) {
                return !rs.next();
            }
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    private Booking map(ResultSet rs) throws SQLException {
        return new Booking(
            rs.getInt("id"),
            rs.getInt("customer_id"),
            rs.getInt("car_id"),
            rs.getDate("start_date").toLocalDate(),
            rs.getDate("end_date").toLocalDate(),
            rs.getDouble("total_price"),
            rs.getString("status")
        );
    }
      
}
