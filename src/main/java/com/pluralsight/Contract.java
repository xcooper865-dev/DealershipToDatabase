package com.pluralsight;

public abstract class Contract {
    private String date;
    private String name;
    private String email;
    private String phone;
    private Vehicle vehicleSold;

    public Contract(String date, String name, String email, Vehicle vehicle) {
        this.date = date;
        this.name = name;
        this.email = email;
        this.vehicleSold = vehicle;
    }

    public String getDate() { return date; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Vehicle getVehicleSold() { return vehicleSold; }

    public void setPhone(String phone) { this.phone = phone; }

    public abstract double getTotalPrice();
    public abstract double geMonthlyPrice();
}
