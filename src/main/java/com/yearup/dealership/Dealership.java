package com.yearup.dealership;

import java.util.ArrayList;
import java.util.List;

// holds all vehicles for sale
public class Dealership {

    // ===== fields =====
    private List<Vehicle> inventory; // list of cars

    // ===== constructor =====
    public Dealership() { // new dealership
        this.inventory = new ArrayList<>();
        seedTestData(); // add starter cars
    }

    // ===== seedTestData =====
    private void seedTestData() { // sample cars
        Vehicle v1 = new Vehicle("VIN100", 2025, "Ford", "Mustang", "Coupe", "Red", 4200, 38500.00);
        Vehicle v2 = new Vehicle("VIN101", 2023, "Honda", "CR-V", "SUV", "White", 15000, 28900.00);
        Vehicle v3 = new Vehicle("VIN102", 2024, "Chevrolet", "Malibu", "Sedan", "Silver", 8000, 25950.00);
        Vehicle v4 = new Vehicle("VIN103", 2022, "Toyota", "Highlander", "SUV", "Blue", 22000, 32999.00);
        Vehicle v5 = new Vehicle("VIN104", 2024, "Tesla", "Model 3", "Sedan", "White", 6000, 42999.00);
        Vehicle v6 = new Vehicle("VIN105", 2021, "Jeep", "Wrangler", "SUV", "Black", 36000, 31800.00);

        inventory.add(v1);
        inventory.add(v2);
        inventory.add(v3);
        inventory.add(v4);
        inventory.add(v5);
        inventory.add(v6);
    }

    // ===== showAllVehicles =====
    public void showAllVehicles() { // print cars
        System.out.println("\n=== CURRENT INVENTORY ===");
        if (inventory.isEmpty()) {
            System.out.println("(No vehicles available)");
        } else {
            for (Vehicle v : inventory) {
                System.out.println(v.getDisplayText());
            }
        }
    }

    // ===== getInventory =====
    public List<Vehicle> getInventory() { // return all cars
        return inventory;
    }

    // ===== findVehicleByVin =====
    public Vehicle findVehicleByVin(String vin) { // find by vin
        for (Vehicle v : inventory) {
            if (v.getVin().equalsIgnoreCase(vin)) {
                return v;
            }
        }
        return null;
    }

    // ===== removeVehicle =====
    public void removeVehicle(Vehicle v) { // remove sold
        inventory.remove(v);
    }

    // ===== addVehicle =====
    public void addVehicle(Vehicle v) { // add new car
        inventory.add(v);
    }
}
