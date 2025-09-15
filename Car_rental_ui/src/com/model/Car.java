
package com.model;

public class Car {
    private int id;
    private String brand;
    private String model;
    private String regNo;
    private double rentPerDay;
    private String status; // AVAILABLE, BOOKED

    public Car() {}

    public Car(int id, String brand, String model, String regNo, double rentPerDay, String status) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.regNo = regNo;
        this.rentPerDay = rentPerDay;
        this.status = status;
    }

    public Car(String brand, String model, String regNo, double rentPerDay, String status) {
        this.brand = brand;
        this.model = model;
        this.regNo = regNo;
        this.rentPerDay = rentPerDay;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public double getRentPerDay() { return rentPerDay; }
    public void setRentPerDay(double rentPerDay) { this.rentPerDay = rentPerDay; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
