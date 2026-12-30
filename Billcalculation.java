import java.util.Scanner;

public class Billcalculation {

    // Sample electricity tariff rates
    private static final double RATE1 = 3.0;
    private static final double RATE2 = 5.0;
    private static final double RATE3 = 7.0;
    private static final double RATE4 = 10.0;

    private static final double FIXED_CHARGE = 50.0;

    // Calculate electricity energy charges
    public static double calculateEnergyCharge(double units) {

        if (!Double.isFinite(units) || units < 0) {
            throw new IllegalArgumentException(
                "Units must be a valid non-negative number."
            );
        }

        double charge;

        if (units <= 100) {
            charge = units * RATE1;

        } else if (units <= 200) {
            charge = (100 * RATE1)
                   + (units - 100) * RATE2;

        } else if (units <= 300) {
            charge = (100 * RATE1)
                   + (100 * RATE2)
                   + (units - 200) * RATE3;

        } else {
            charge = (100 * RATE1)
                   + (100 * RATE2)
                   + (100 * RATE3)
                   + (units - 300) * RATE4;
        }

        return charge;
    }

    // Calculate total bill
    public static double calculateTotalBill(double units) {
        return calculateEnergyCharge(units) + FIXED_CHARGE;
    }

    // Display electricity bill
    public static void displayBill(String name, double units) {

        double energyCharge = calculateEnergyCharge(units);
        double totalBill = calculateTotalBill(units);

        System.out.println("\n================================");
        System.out.println("      ELECTRICITY BILL");
        System.out.println("================================");

        System.out.println("Customer Name: " + name);

        System.out.printf(
            "Units Consumed: %.2f kWh%n", units
        );

        System.out.printf(
            "Energy Charges: Rs. %.2f%n", energyCharge
        );

        System.out.printf(
            "Fixed Charges: Rs. %.2f%n", FIXED_CHARGE
        );

        System.out.println("--------------------------------");

        System.out.printf(
            "Total Bill: Rs. %.2f%n", totalBill
        );

        System.out.println("================================");
    }

    // Main method
    public static
