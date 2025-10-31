package com.yearup.dealership;

// contract for leasing
public class LeaseContract extends Contract {

    // ===== lease-specific fields =====
    private double expectedEndingValue; // car value after lease
    private double leaseFee;            // lease fee $

    // ===== constructor =====
    public LeaseContract(String date,
                         String customerName,
                         String customerEmail,
                         Vehicle vehicleSold) { // build lease
        super(date, customerName, customerEmail, vehicleSold);

        double price = vehicleSold.getPrice();

        this.expectedEndingValue = price * 0.50; // 50%
        this.leaseFee = price * 0.07;            // 7%
    }

    // ===== getters =====
    public double getExpectedEndingValue() { // get end value
        return expectedEndingValue;
    }

    public double getLeaseFee() { // get lease fee
        return leaseFee;
    }

    // ===== total price =====
    // For lease total cost: (price - endingValue + leaseFee)
    // This is basically what you're paying over the lease term.
    @Override
    public double getTotalPrice() { // full lease cost
        double price = getVehicleSold().getPrice();
        return (price - expectedEndingValue) + leaseFee;
    }

    // ===== monthly payment =====
    @Override
    public double getMonthlyPayment() { // monthly lease
        // all leases: 4.0% APR, 36 months
        double apr = 0.04;
        int months = 36;

        double monthlyRate = apr / 12.0;

        double leaseTotal = getTotalPrice();

        double payment = (leaseTotal * monthlyRate) /
                (1 - Math.pow(1 + monthlyRate, -months));

        return payment;
    }
}
