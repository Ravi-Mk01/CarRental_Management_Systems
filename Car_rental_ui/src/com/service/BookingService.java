
package com.service;

import com.dao.UI_Booking_DAO;
import com.dao.CarDAO;
import com.dao.BookingDAO;
import com.model.Booking;
import com.model.Car;
import java.time.LocalDate;
import java.util.List;

public class BookingService {
    private final UI_Booking_DAO uiDao = new UI_Booking_DAO();
    private final CarDAO carDAO = new CarDAO();
    private final BookingDAO bookingDAO = new BookingDAO();

    public Booking book(int customerId, int carId, String start, String end) {
        Car c = carDAO.findById(carId);
        if (c == null) return null;
        LocalDate s = LocalDate.parse(start);
        LocalDate e = LocalDate.parse(end);
        return uiDao.bookCar(customerId, carId, s, e, c.getRentPerDay());
    }

    public boolean cancel(int bookingId, int carId) {
        return uiDao.cancelBooking(bookingId, carId);
    }

    public List<Booking> myBookings(int customerId) {
        return bookingDAO.getBookingsByCustomer(customerId);
    }
}
