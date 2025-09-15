
package com.service;

import com.dao.CarDAO;
import com.model.Car;
import java.util.List;

public class CarService {
    private final CarDAO dao = new CarDAO();

    public boolean addCar(String brand, String model, String regNo, double rent) {
        return dao.addCar(new Car(brand, model, regNo, rent, "AVAILABLE"));
    }

    public List<Car> allCars() { return dao.getAllCars(); }
    public List<Car> availableCars() { return dao.getCarsByStatus("AVAILABLE"); }
    public List<Car> bookedCars() { return dao.getCarsByStatus("BOOKED"); }
    public boolean removeCar(int id) { return dao.removeCar(id); }
    public boolean updateRent(int id, double rent) { return dao.updateCarRent(id, rent); }
    public com.model.Car find(int id) { return dao.findById(id); }
}
