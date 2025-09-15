
package com.dao;

import com.model.Booking;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class UI_Booking_DAO {
    private final BookingDAO bookingDAO = new BookingDAO();
    private final CarDAO carDAO = new CarDAO();

    public Booking bookCar(int customerId, int carId, LocalDate start, LocalDate end, double rentPerDay) {
        long days = ChronoUnit.DAYS.between(start, end) + 1;
        if (days <= 0) throw new IllegalArgumentException("End date must be after or equal to start date.");

        // Check availability
        if (!bookingDAO.isCarAvailableBetween(carId, start, end)) {
            return null;
        }

        double total = days * rentPerDay;
        Booking b = new Booking(customerId, carId, start, end, total, "BOOKED");
        if (bookingDAO.createBooking(b)) {
            carDAO.updateStatus(carId, "BOOKED");
            return b;
        }
        return null;
    }

    public boolean cancelBooking(int bookingId, int carId) {
        boolean ok = bookingDAO.cancelBooking(bookingId);
        if (ok) {
            carDAO.updateStatus(carId, "AVAILABLE");
        }
        return ok;
    }
}
