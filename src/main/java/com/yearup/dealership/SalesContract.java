package com.yearup.dealership;

// contract for a normal sale
public class SalesContract extends Contract {

    // ===== sales-specific fields =====
    private double salesTaxAmount;     // tax $
    private double recordingFee;       // DMV fee $
    private double processingFee;      // dealer fee $
    private boolean isFinanced;        // financed?

    // ===== constructor =====
    public SalesContract(String date,
                         String customerName,
                         String customerEmail,
                         Vehicle vehicleSold,
                         boolean isFinanced) { // build sale
        super(date, customerName, customerEmail, vehicleSold);

        double price = vehicleSold.getPrice();

        this.salesTaxAmount = price * 0.05; // 5% tax
        this.recordingFee = 100.00; // flat $100

        if (price < 10000) {
            this.processingFee = 295.00;
        } else {
            this.processingFee = 495.00;
        }

        this.isFinanced = isFinanced;
    }

    // ===== getters =====
    public double getSalesTaxAmount() { // get tax
        return salesTaxAmount;
    }

    public double getRecordingFee() { // get record fee
        return recordingFee;
    }

    public double getProcessingFee() { // get proc fee
        return processingFee;
    }

    public boolean getIsFinanced() { // get financed?
        return isFinanced;
    }

    // ===== total price =====
    @Override
    public double getTotalPrice() { // full sale cost
        double basePrice = getVehicleSold().getPrice();
        return basePrice + salesTaxAmount + recordingFee + processingFee;
    }

    // ===== monthly payment =====
    @Override
    public double getMonthlyPayment() { // monthly loan
        if (!isFinanced) {
            return 0.0; // no loan
        }

        // decide which loan rule applies
        double basePrice = getVehicleSold().getPrice();
        double loanAmount = getTotalPrice(); // finance full total

        double apr;        // interest rate
        int months;        // term length months

        if (basePrice >= 10000) {
            apr = 0.0425;  // 4.25%
            months = 48;   // 48 months
        } else {
            apr = 0.0525;  // 5.25%
            months = 24;   // 24 months
        }

        // standard car loan formula:
        // payment = P * (r / 12) / (1 - (1 + r/12)^(-months))
        double monthlyRate = apr / 12.0;
        double payment = (loanAmount * monthlyRate) /
                (1 - Math.pow(1 + monthlyRate, -months));

        return payment;
    }
}
