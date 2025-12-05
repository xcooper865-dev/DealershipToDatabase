package com.pluralsight;

import javax.sql.DataSource;
import java.util.List;

public class UserInterface {

    private final VehicleDao vehicleDao;

    private final DealershipDao dealershipDao;

    private final SalesDao salesDao;

    private final LeaseDao leaseDao;



    public UserInterface(DataSource dataSource){

        this.vehicleDao = new VehicleDao(dataSource);
        this.dealershipDao = new DealershipDao(dataSource);
        this.salesDao = new SalesDao(dataSource);
        this.leaseDao = new LeaseDao(dataSource);
    }

    public void display(){
        boolean running = true;
        while (running){

            System.out.println("What is your choice ?");
            System.out.println("1) Display All vehicles");
            System.out.println("2) Find vehicles by price");
            System.out.println("3) Add a vehicle");
            System.out.println("4) Remove a vehicle");
            System.out.println("5) Create a sales contract");
            System.out.println("6) Create a lease contract ");
            System.out.println("0) Exit");

            int option = ConsoleHelper.promptForInt("Select an Option");

            try {
                switch (option){
                    case 1 -> listAllVehicles();
                    case 2 -> findByPrice();
                    case 3 -> addVehicle();
                    case 4 -> removevehicle();
                    case 5 -> createSale();
                    case 6 -> createLease();
                    case 0 -> {
                        System.out.println("Goodbye");
                        running = false;
                    }
                    default -> System.out.println("Invalid option");
                }

            } catch (Exception e) {
                System.out.println("operation failed:"+ e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void listAllVehicles() throws Exception{
        List<Vehicle> list = vehicleDao.getAllVehicles();
        if (list.isEmpty()) System.out.println("No vehicles found");
        else list.forEach(vehicle -> System.out.printf("%s | %s %s | %d | %s | $%.2f | sold=%b%n",
                vehicle.getVin(), vehicle.getMake(), vehicle.getModel(), vehicle.getYear(), vehicle.getColor(), vehicle.getPrice(), vehicle.isSold()));
    }

    private void findByPrice() throws Exception{
        double min = ConsoleHelper.promptForDouble("Minimum price");
        double max = ConsoleHelper.promptForDouble("Maximum price");
        var list = vehicleDao.findByPriceRange(min,max);
        list.forEach(vehicle -> System.out.printf("%s | %s %s | $%.2f%n",
                vehicle.getVin(), vehicle.getMake(), vehicle.getModel(), vehicle.getPrice()));
    }

    private void addVehicle() throws Exception{
        String vin = ConsoleHelper.promptForString("VIN");
        int year = ConsoleHelper.promptForInt("Year");
        String make = ConsoleHelper.promptForString("Make");
        String model = ConsoleHelper.promptForString("Model");
        String color = ConsoleHelper.promptForString("Color");
        double price = ConsoleHelper.promptForDouble("Price");
        int dealershipID = ConsoleHelper.promptForInt("Dealership ID ");
        Vehicle vehicle = new Vehicle(vin,make,model,year, color,price,dealershipID,false);
        boolean ok = vehicleDao.addVehicle(vehicle);
        System.out.println(ok ? "Vehicle Added ": "Failed to find vehicle");
    }

    private void removevehicle() throws Exception{
        String vin = ConsoleHelper.promptForString("Vin to remove");
        boolean ok = vehicleDao.removeVehicle(vin);
        System.out.println(ok ? "Vehicle Removed": "Vehicle not Found");
    }

    private void createSale() throws Exception {
        String vin = ConsoleHelper.promptForString("VIN for sale");
        Vehicle v = vehicleDao.getByVin(vin);
        if (v == null) {
            System.out.println("Vehicle not found");
            return;
        }
        String name = ConsoleHelper.promptForString("Customer name");
        String phone = ConsoleHelper.promptForString("Customer phone");
        String date = ConsoleHelper.promptForString("Sale date (YYYY-MM-DD)");
        boolean finance = ConsoleHelper.promptForString("Finance? (yes/no)").equalsIgnoreCase("yes");
        SalesContract sc = new SalesContract(name, phone, date, v, finance);
        boolean saved = salesDao.saveSalesContract(sc);
        if (saved) System.out.println("Sale recorded.");
        else System.out.println("Failed saving sale.");
    }
    private void createLease() throws Exception {
        String vin = ConsoleHelper.promptForString("VIN for lease");
        Vehicle v = vehicleDao.getByVin(vin);
        if (v == null) {
            System.out.println("Vehicle not found");
            return;
        }

        String name = ConsoleHelper.promptForString("Customer name");
        String phone = ConsoleHelper.promptForString("Customer phone");
        String email = ConsoleHelper.promptForString("Customer email");
        String date = ConsoleHelper.promptForString("Lease date (YYYY-MM-DD)");

        LeaseContract lc = new LeaseContract(date, name, email, v);
        lc.setPhone(phone);

        boolean saved = leaseDao.saveLeaseContract(lc);
        System.out.println(saved ? "Lease recorded." : "Failed saving lease.");
    }

}

