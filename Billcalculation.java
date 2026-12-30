import java.util.Scanner;

public class Billcalculation {

    // Electricity tariff rates (sample rates)
    static final double RATE1 = 3.0;
    static final double RATE2 = 5.0;
    static final double RATE3 = 7.0;
    static final double RATE4 = 10.0;

    // Fixed electricity charge
    static final double FIXED_CHARGE = 50.0;

    // Method to calculate energy charges
    public static double calculateEnergyCharge(double units) {

        if (!Double.isFinite(units) || units < 0) {
            throw new IllegalArgumentException(
                "Electricity units must be a valid non-negative number."
            );
        }

        double energyCharge = 0;

        if (units <= 100) {

            energyCharge = units * RATE1;

        } else if (units <= 200) {

            energyCharge =
                (100 * RATE1) +
                ((units - 100) * RATE2);

        } else if (units <= 300) {

            energyCharge =
                (100 * RATE1) +
                (100 * RATE2) +
                ((units - 200) * RATE3);

        } else {

            energyCharge =
                (100 * RATE1) +
                (100 * RATE2) +
                (100 * RATE3) +
                ((units - 300) * RATE4);
        }

        return energyCharge;
    }

    // Method to calculate total electricity bill
    public static double calculateTotalBill(double units) {

        double energyCharge = calculateEnergyCharge(units);

        return energyCharge + FIXED_CHARGE;
    }

    // Method to display electricity bill
    public static void displayBill(String name, double units) {

        double energyCharge = calculateEnergyCharge(units);

        double totalBill = calculateTotalBill(units);

     
