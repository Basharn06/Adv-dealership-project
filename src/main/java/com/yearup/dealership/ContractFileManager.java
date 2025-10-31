package com.yearup.dealership;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// writes contract data to file
public class ContractFileManager {

    private String fileName = "contracts.csv"; // file name

    // ===== saveContract =====
    public void saveContract(Contract contract) { // save contract
        // build the line of text
        String line = buildContractLine(contract);

        // append to file
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) {
            writer.println(line);
        } catch (IOException e) {
            System.out.println("ERROR: could not write contract to file.");
        }
    }

    // ===== buildContractLine =====
    private String buildContractLine(Contract contract) { // make csv row
        Vehicle v = contract.getVehicleSold();

        // shared stuff first
        StringBuilder sb = new StringBuilder();
        // CONTRACT_TYPE|DATE|CUSTOMER_NAME|CUSTOMER_EMAIL|VIN|YEAR|MAKE|MODEL|VEHICLE_TYPE|COLOR|ODOMETER|VEHICLE_PRICE|...|TOTAL_PRICE|MONTHLY_PAYMENT

        if (contract instanceof SalesContract sc) {
            sb.append("SALE").append("|");
            sb.append(contract.getDate()).append("|");
            sb.append(contract.getCustomerName()).append("|");
            sb.append(contract.getCustomerEmail()).append("|");
            sb.append(v.getVin()).append("|");
            sb.append(v.getYear()).append("|");
            sb.append(v.getMake()).append("|");
            sb.append(v.getModel()).append("|");
            sb.append(v.getVehicleType()).append("|");
            sb.append(v.getColor()).append("|");
            sb.append(v.getOdometer()).append("|");
            sb.append(v.getPrice()).append("|");

            // sale-specific fields:
            sb.append(sc.getSalesTaxAmount()).append("|");
            sb.append(sc.getRecordingFee()).append("|");
            sb.append(sc.getProcessingFee()).append("|");
            sb.append(sc.getTotalPrice()).append("|");
            sb.append(sc.getIsFinanced() ? "YES" : "NO").append("|");
            sb.append(sc.getMonthlyPayment());

        } else if (contract instanceof LeaseContract lc) {
            sb.append("LEASE").append("|");
            sb.append(contract.getDate()).append("|");
            sb.append(contract.getCustomerName()).append("|");
            sb.append(contract.getCustomerEmail()).append("|");
            sb.append(v.getVin()).append("|");
            sb.append(v.getYear()).append("|");
            sb.append(v.getMake()).append("|");
            sb.append(v.getModel()).append("|");
            sb.append(v.getVehicleType()).append("|");
            sb.append(v.getColor()).append("|");
            sb.append(v.getOdometer()).append("|");
            sb.append(v.getPrice()).append("|");

            // lease-specific fields:
            sb.append(lc.getExpectedEndingValue()).append("|");
            sb.append(lc.getLeaseFee()).append("|");
            sb.append(lc.getTotalPrice()).append("|");
            sb.append(lc.getMonthlyPayment());
        }

        return sb.toString();
    }
}
