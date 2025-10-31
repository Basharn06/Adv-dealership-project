package com.yearup.dealership;

// main entry point for the app
public class Main {

    // ===== main =====
    public static void main(String[] args) { // run app
        System.out.println("🚗 Welcome to the Car Dealership System 🚗");
        System.out.println("------------------------------------------");

        // create dealership (loads sample inventory)
        Dealership dealership = new Dealership();

        // create user interface and pass dealership into it
        UserInterface ui = new UserInterface(dealership);

        // start the program menu
        ui.display();

        System.out.println("\n🏁 Program closed. Goodbye!");
    }
}
