package com.joysistvi.printingapp.cliview;

import com.joysistvi.printingapp.service.PrintOrderService;
import java.math.BigDecimal;
import java.util.Scanner;

// CLI view for creating, searching, and updating printing orders.
public class PrintOrderView {

    private final PrintOrderService printOrderService;
    private final Scanner scanner;

    public PrintOrderView(PrintOrderService printOrderService, Scanner scanner) {
        this.printOrderService = printOrderService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== ORDER MANAGEMENT ===");
            System.out.println("[1] View All Orders");
            System.out.println("[2] Create Order");
            System.out.println("[3] Update Order Status");
            System.out.println("[4] Search Order");
            System.out.println("[5] Try Cost Computation Demo");
            System.out.println("[0] Back");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> showTodo("View All Orders", "printOrderService.getAllOrders()");
                case 2 -> showTodo("Create Order", "printOrderService.createOrder(...)");
                case 3 -> showTodo("Update Order Status", "printOrderService.updateOrderStatus(orderId, newStatus)");
                case 4 -> showTodo("Search Order", "printOrderService.searchOrdersByCustomerName(keyword)");
                case 5 -> runCostComputationDemo();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void runCostComputationDemo() {
        System.out.println("\n=== COST COMPUTATION DEMO ===");
        System.out.println("This demo works without the database. It tests the main formulas.");

        BigDecimal unitPrice = promptForBigDecimal("Unit price: PHP ");
        BigDecimal unitCost = promptForBigDecimal("Unit cost: PHP ");
        int quantity = promptForInt("Quantity: ");
        BigDecimal downPayment = promptForBigDecimal("Down payment: PHP ");

        BigDecimal total = printOrderService.calculateTotal(unitPrice, quantity);
        BigDecimal balance = printOrderService.calculateBalance(total, downPayment);
        BigDecimal estimatedProfit = printOrderService.calculateEstimatedProfit(unitPrice, unitCost, quantity);

        System.out.println("\n----- COMPUTATION RESULT -----");
        System.out.printf("Total Amount     : PHP %.2f%n", total.doubleValue());
        System.out.printf("Remaining Balance: PHP %.2f%n", balance.doubleValue());
        System.out.printf("Estimated Profit : PHP %.2f%n", estimatedProfit.doubleValue());
        System.out.println("Formulas: total = unit price × quantity; balance = total − payment; profit = (price − cost) × quantity");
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
                System.out.println("Invalid input. Please enter a valid whole number.");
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
