import java.util.Scanner;

public class SimpleInterestApp {

    // Constant target amount
    static final double TARGET_AMOUNT = 10000;

    public static void main(String[] args) {
        run();
    }

    // Main method to run the app
    public static void run() {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Simple Interest Calculator ===");

        // User inputs
        System.out.print("Enter Principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter Rate (%): ");
        double rate = input.nextDouble();

        System.out.print("Enter Time (years): ");
        double time = input.nextDouble();

        // Calculate total amount
        double totalAmount = calculateTotal(principal, rate, time);

        // Check target
        boolean targetReached = isTargetReached(totalAmount);

        // Output results
        System.out.println("Total Amount: " + totalAmount);

        if (targetReached) {
            System.out.println("Target reached!");
        } else {
            System.out.println("Target not reached.");
        }
    }

    // Method to calculate total using simple interest
    public static double calculateTotal(double p, double r, double t) {

        double interest = (p * r * t) / 100;
        double total = p + interest;

        return total;
    }

    // Method to check if target is reached
    public static boolean isTargetReached(double total) {

        if (total >= TARGET_AMOUNT) {
            return true;
        } else {
            return false;
        }
    }
}