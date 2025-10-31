package com.yearup.dealership;

import java.util.Scanner;

// handles menu / user input
public class UserInterface {

    private Scanner scanner = new Scanner(System.in);
    private Dealership dealership;
    private ContractFileManager fileManager = new ContractFileManager();

    // ===== constructor =====
    public UserInterface(Dealership dealership) { // build ui
        this.dealership = dealership;
    }

    // ===== display =====
    public void display() { // menu loop
        boolean running = true;

        while (running) {
            System.out.println("\n========== DEALERSHIP ==========");
            System.out.println("1) Show all vehicles");
            System.out.println("2) Sell / Lease a vehicle");
            System.out.println("3) Add a vehicle");
            System.out.println("4) Find vehicle by VIN");
            System.out.println("0) Exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleShowAll();      // option 1
                    break;
                case "2":
                    handleSellOrLease(); // option 2
                    break;
                case "3":
                    handleAddVehicle();  // option 3
                    break;
                case "4":
                    handleFindByVin();   // option 4
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }

        System.out.println("\n🏁 Program closed. Goodbye!");
    }

    // ===== handleShowAll =====
    private void handleShowAll() { // show inventory
        dealership.showAllVehicles();
    }

    // ===== handleFindByVin =====
    private void handleFindByVin() { // search vin
        System.out.print("Enter VIN to search: ");
        String vin = scanner.nextLine().trim();

        Vehicle v = dealership.findVehicleByVin(vin);

        if (v == null) {
            System.out.println("No vehicle found with VIN " + vin + ".");
        } else {
            System.out.println("Vehicle found:");
            System.out.println(v.getDisplayText());
        }
    }

    // ===== handleAddVehicle =====
    private void handleAddVehicle() { // add car
        System.out.println("\n=== ADD VEHICLE ===");

        System.out.print("VIN: ");
        String vin = scanner.nextLine().trim();

        System.out.print("Year (number): ");
        int year = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Make (brand): ");
        String make = scanner.nextLine().trim();

        System.out.print("Model: ");
        String model = scanner.nextLine().trim();

        System.out.print("Type (SUV / Sedan / Truck / etc): ");
        String type = scanner.nextLine().trim();

        System.out.print("Color: ");
        String color = scanner.nextLine().trim();

        System.out.print("Odometer (miles): ");
        int miles = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Price (number): ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        Vehicle v = new Vehicle();
        v.setVin(vin);
        v.setYear(year);
        v.setMake(make);
        v.setModel(model);
        v.setVehicleType(type);
        v.setColor(color);
        v.setOdometer(miles);
        v.setPrice(price);

        dealership.addVehicle(v);

        System.out.println("Vehicle added:");
        System.out.println(v.getDisplayText());
    }

    // ===== handleSellOrLease =====
    private void handleSellOrLease() { // create contract
        System.out.println("\n=== SELL / LEASE VEHICLE ===");

        System.out.print("Enter VIN of vehicle to sell/lease: ");
        String vin = scanner.nextLine().trim();

        Vehicle chosen = dealership.findVehicleByVin(vin);
        if (chosen == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        // show vehicle
        System.out.println("Selected: " + chosen.getDisplayText());

        // collect customer info
        System.out.print("Customer name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Customer email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Date (YYYYMMDD): ");
        String date = scanner.nextLine().trim();

        // ask sale or lease
        System.out.print("Type of deal (SALE or LEASE): ");
        String type = scanner.nextLine().trim().toUpperCase();

        Contract contract = null;

        if (type.equals("SALE")) {
            // ask if finance
            System.out.print("Finance? (YES/NO): ");
            String fin = scanner.nextLine().trim().toUpperCase();
            boolean isFinanced = fin.equals("YES");

            contract = new SalesContract(
                    date,
                    name,
                    email,
                    chosen,
                    isFinanced
            );

        } else if (type.equals("LEASE")) {
            // lease rule: can't lease cars older than 3 years
            // NOTE: using 2025 as 'current year' right now
            int currentYear = 2025;
            int carYear = chosen.getYear();
            if (currentYear - carYear > 3) {
                System.out.println("SORRY: cannot lease vehicles older than 3 years.");
                return;
            }

            contract = new LeaseContract(
                    date,
                    name,
                    email,
                    chosen
            );
        } else {
            System.out.println("Invalid deal type. Must be SALE or LEASE.");
            return;
        }

        // show summary
        System.out.println("\n--- CONTRACT SUMMARY ---");
        System.out.println("Customer: " + contract.getCustomerName());
        System.out.println("Email: " + contract.getCustomerEmail());
        System.out.println("Vehicle: " + chosen.getYear() + " " + chosen.getMake() + " " + chosen.getModel());
        System.out.println("TOTAL COST: $" + contract.getTotalPrice());
        System.out.println("MONTHLY: $" + contract.getMonthlyPayment());

        // save contract to file
        fileManager.saveContract(contract);
        System.out.println("Saved to contracts.csv.");

        // remove car from inventory (sold / leased out)
        dealership.removeVehicle(chosen);
        System.out.println("Vehicle removed from inventory.");
    }
}
