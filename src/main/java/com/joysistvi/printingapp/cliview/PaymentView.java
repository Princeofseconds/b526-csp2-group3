package com.joysistvi.printingapp.cliview;

import com.joysistvi.printingapp.service.PaymentService;
import java.math.BigDecimal;
import java.util.Scanner;

// CLI view for recording down payments, balance payments, and full payments.
public class PaymentView {

    private final PaymentService paymentService;
    private final Scanner scanner;

    public PaymentView(PaymentService paymentService, Scanner scanner) {
        this.paymentService = paymentService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== PAYMENT MANAGEMENT ===");
            System.out.println("[1] Record Payment");
            System.out.println("[2] Try Balance Computation Demo");
            System.out.println("[0] Back");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> showTodo("Record Payment", "paymentService.recordPayment(orderId, amount, paymentType)");
                case 2 -> runBalanceComputationDemo();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void runBalanceComputationDemo() {
        System.out.println("\n=== BALANCE COMPUTATION DEMO ===");
        BigDecimal currentBalance = promptForBigDecimal("Current balance: PHP ");
        BigDecimal paymentAmount = promptForBigDecimal("Payment amount: PHP ");
        BigDecimal newBalance = paymentService.calculateNewBalance(currentBalance, paymentAmount);

        System.out.printf("New Balance: PHP %.2f%n", newBalance.doubleValue());
        System.out.println("Formula: new balance = current balance − payment amount");
        pressEnterToContinue();
    }

    private void showTodo(String featureName, String serviceCall) {
        System.out.println("\n" + featureName + " is not implemented yet.");
        System.out.println("Programmer Note: connect this menu to " + serviceCall + " after the JDBC repository is finished.");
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

    private BigDecimal promptForBigDecimal(String promptMessage) {
        while (true) {
            System.out.print(promptMessage);
            String input = scanner.nextLine().trim();
            try {
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid amount.");
            }
        }
    }
}
