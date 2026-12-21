package com.joysistvi.printingapp.cliview;

import com.joysistvi.printingapp.service.PaymentService;
import com.joysistvi.printingapp.service.PrintOrderService;
import java.util.Scanner;

// CLI view for owner/admin reports.
public class ReportView {

    private final PrintOrderService printOrderService;
    private final PaymentService paymentService;
    private final Scanner scanner;

    public ReportView(PrintOrderService printOrderService, PaymentService paymentService, Scanner scanner) {
        this.printOrderService = printOrderService;
        this.paymentService = paymentService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== SALES AND PROFIT REPORT ===");
            System.out.println("[1] View Report Plan");
            System.out.println("[0] Back");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> showReportPlan();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void showReportPlan() {
        System.out.println("\nThe owner report should include:");
        System.out.println("- Total orders");
        System.out.println("- Total sales");
        System.out.println("- Payments collected");
        System.out.println("- Unpaid balance");
        System.out.println("- Estimated cost");
        System.out.println("- Estimated profit");
        System.out.println("\nProgrammer Note: compute sales from print_orders and payments from the payments table.");
        System.out.println("Use the service layer for formulas, then use the repository layer for SQL totals.");
        pressEnterToContinue();
    }

    private void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private int promptForInt(String promptMessage) {
        while (true) {
            System.out.print(promptMessage);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
