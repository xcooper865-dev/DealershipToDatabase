package com.pluralsight;

public class Vehicle {

    private String vin;
    private int year;
    private String make;
    private String model;
    private String vehicleType;
    private String color;
    private int odometer;
    private double price;
    private int dealershipId;
    private boolean sold;

    // Main constructor that your DAO uses
    public Vehicle(String vin, String make, String model, int year,
                   String color, double price, int dealershipId, boolean sold) {
        this.vin = vin;
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.price = price;
        this.dealershipId = dealershipId;
        this.sold = sold;
    }

    // FULL constructor if you need vehicleType + mileage
    public Vehicle(String vin, int year, String make, String model,
                   String vehicleType, String color, int odometer,
                   double price, int dealershipId, boolean sold) {
        this.vin = vin;
        this.year = year;
        this.make = make;
        this.model = model;
        this.vehicleType = vehicleType;
        this.color = color;
        this.odometer = odometer;
        this.price = price;
        this.dealershipId = dealershipId;
        this.sold = sold;
    }

    // ---- Getters and Setters ----

    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getOdometer() { return odometer; }
    public void setOdometer(int odometer) { this.odometer = odometer; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getDealershipId() { return dealershipId; }
    public void setDealershipId(int dealershipId) { this.dealershipId = dealershipId; }

    public boolean isSold() { return sold; }
    public void setSold(boolean sold) { this.sold = sold; }

    @Override
    public String toString() {
        return year + " " + make + " " + model + " (" + vin + ") - $" + price;
    }
}
