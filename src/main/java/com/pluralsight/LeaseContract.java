package com.pluralsight;

public class LeaseContract extends Contract {
    private double expectedEndValue;
    private double leaseFee;

    public LeaseContract(String date, String customerName, String customerEmail, Vehicle vehicle) {
        super(date, customerName, customerEmail, vehicle);
        this.expectedEndValue = vehicle.getPrice() * 0.50;
        this.leaseFee = vehicle.getPrice() * 0.07;
    }

    public double getExpectedEndValue() { return expectedEndValue; }
    public double getLeaseFee() { return leaseFee; }

    @Override
    public double getTotalPrice() {
        return (getVehicleSold().getPrice() - expectedEndValue) + leaseFee;
    }

    @Override
    public double geMonthlyPrice() {
        int numberOfPayments = 36;
        double interestRate = 4.0 / 100 / 12;
        double loanAmount = getTotalPrice();
        return loanAmount * (interestRate * Math.pow(1 + interestRate, numberOfPayments)) /
                (Math.pow(1 + interestRate, numberOfPayments) - 1);
    }
}
