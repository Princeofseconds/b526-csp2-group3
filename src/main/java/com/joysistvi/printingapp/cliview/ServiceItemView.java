package com.joysistvi.printingapp.cliview;

import com.joysistvi.printingapp.service.ServiceItemService;
import java.util.Scanner;

// CLI view for services, prices, and costs.
public class ServiceItemView {

    private final ServiceItemService serviceItemService;
    private final Scanner scanner;

    public ServiceItemView(ServiceItemService serviceItemService, Scanner scanner) {
        this.serviceItemService = serviceItemService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== SERVICES AND PRICES ===");
            System.out.println("[1] View Services");
            System.out.println("[2] Add Service");
            System.out.println("[3] Update Service Price/Cost");
            System.out.println("[4] Search Service");
            System.out.println("[5] Archive Service");
            System.out.println("[0] Back");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> showTodo("View Services", "serviceItemService.getAllActiveServiceItems()");
                case 2 -> showTodo("Add Service", "serviceItemService.createServiceItem(...)");
                case 3 -> showTodo("Update Service Price/Cost", "serviceItemService.updateServiceItem(...)");
                case 4 -> showTodo("Search Service", "serviceItemService.searchServiceItems(keyword)");
                case 5 -> showTodo("Archive Service", "serviceItemService.archiveServiceItem(id)");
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
