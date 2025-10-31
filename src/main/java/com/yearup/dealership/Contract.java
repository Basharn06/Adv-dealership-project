package com.yearup.dealership;

// abstract base contract
public abstract class Contract {

    // ===== shared fields =====
    private String date;           // contract date
    private String customerName;   // buyer name
    private String customerEmail;  // buyer email
    private Vehicle vehicleSold;   // vehicle info
    // totalPrice and monthlyPayment are NOT stored directly
    // they are calculated differently based on contract type

    // ===== constructor =====
    public Contract(String date,
                    String customerName,
                    String customerEmail,
                    Vehicle vehicleSold) { // build contract
        this.date = date;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.vehicleSold = vehicleSold;
    }

    // ===== getters/setters =====
    public String getDate() { // get date
        return date;
    }

    public void setDate(String date) { // set date
        this.date = date;
    }

    public String getCustomerName() { // get name
        return customerName;
    }

    public void setCustomerName(String customerName) { // set name
        this.customerName = customerName;
        ;
    }

    public String getCustomerEmail() { // get email
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) { // set email
        this.customerEmail = customerEmail;
    }

    public Vehicle getVehicleSold() { // get car
        return vehicleSold;
    }

    public void setVehicleSold(Vehicle vehicleSold) { // set car
        this.vehicleSold = vehicleSold;
    }

    // ===== abstract pricing =====
    public abstract double getTotalPrice(); // full cost

    public abstract double getMonthlyPayment(); // monthly pay
}
