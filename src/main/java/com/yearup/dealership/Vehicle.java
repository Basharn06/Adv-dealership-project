package com.yearup.dealership;

// info about one vehicle
public class Vehicle {

    // ===== fields =====
    private String vin;         // car id
    private int year;           // car year
    private String make;        // brand
    private String model;       // model
    private String vehicleType; // type (SUV, sedan, etc.)
    private String color;       // color
    private int odometer;       // miles
    private double price;       // price $

    // ===== empty constructor =====
    public Vehicle() { // blank vehicle
    }

    // ===== full constructor (optional use) =====
    public Vehicle(String vin,
                   int year,
                   String make,
                   String model,
                   String vehicleType,
                   String color,
                   int odometer,
                   double price) { // build vehicle
        this.vin = vin;
        this.year = year;
        this.make = make;
        this.model = model;
        this.vehicleType = vehicleType;
        this.color = color;
        this.odometer = odometer;
        this.price = price;
    }

    // ===== getters / setters =====
    public String getVin() { // get vin
        return vin;
    }

    public void setVin(String vin) { // set vin
        this.vin = vin;
    }

    public int getYear() { // get year
        return year;
    }

    public void setYear(int year) { // set year
        this.year = year;
    }

    public String getMake() { // get make
        return make;
    }

    public void setMake(String make) { // set make
        this.make = make;
    }

    public String getModel() { // get model
        return model;
    }

    public void setModel(String model) { // set model
        this.model = model;
    }

    public String getVehicleType() { // get type
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) { // set type
        this.vehicleType = vehicleType;
    }

    public String getColor() { // get color
        return color;
    }

    public void setColor(String color) { // set color
        this.color = color;
    }

    public int getOdometer() { // get miles
        return odometer;
    }

    public void setOdometer(int odometer) { // set miles
        this.odometer = odometer;
    }

    public double getPrice() { // get price
        return price;
    }

    public void setPrice(double price) { // set price
        this.price = price;
    }

    // ===== getDisplay =====
    public String getDisplayText() { // pretty print
        return vin + " | " + year + " " + make + " " + model +
                " | " + vehicleType +
                " | " + color +
                " | " + odometer + " mi" +
                " | $" + price;
    }
}
