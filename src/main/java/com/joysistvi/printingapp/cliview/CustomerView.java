package com.joysistvi.printingapp.cliview;

import com.joysistvi.printingapp.service.CustomerService;
import java.util.Scanner;

// CLI view for customer records.
public class CustomerView {

    private final CustomerService customerService;
    private final Scanner scanner;

    public CustomerView(CustomerService customerService, Scanner scanner) {
        this.customerService = customerService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== CUSTOMER MANAGEMENT ===");
            System.out.println("[1] View Active Customers");
            System.out.println("[2] Add Customer");
            System.out.println("[3] Update Customer");
            System.out.println("[4] Search Customer");
            System.out.println("[5] Archive Customer");
            System.out.println("[0] Back");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> showTodo("View Active Customers", "customerService.getAllActiveCustomers()");
                case 2 -> showTodo("Add Customer", "customerService.createCustomer(name, contactNumber)");
                case 3 -> showTodo("Update Customer", "customerService.updateCustomer(id, name, contactNumber)");
                case 4 -> showTodo("Search Customer", "customerService.searchCustomers(keyword)");
                case 5 -> showTodo("Archive Customer", "customerService.archiveCustomer(id)");
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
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
}
