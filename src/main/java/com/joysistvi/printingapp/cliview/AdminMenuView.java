package com.joysistvi.printingapp.cliview;

import java.util.Scanner;

// CLI view for the owner/admin menu.
public class AdminMenuView {

    private final CustomerView customerView;
    private final ServiceItemView serviceItemView;
    private final UserView userView;
    private final PrintOrderView printOrderView;
    private final ReportView reportView;
    private final Scanner scanner;

    public AdminMenuView(CustomerView customerView, ServiceItemView serviceItemView, UserView userView,
                         PrintOrderView printOrderView, ReportView reportView, Scanner scanner) {
        this.customerView = customerView;
        this.serviceItemView = serviceItemView;
        this.userView = userView;
        this.printOrderView = printOrderView;
        this.reportView = reportView;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n------------- ADMIN MENU -------------");
            System.out.println("[1] Manage Customers");
            System.out.println("[2] Manage Services and Prices");
            System.out.println("[3] Manage Staff Accounts");
            System.out.println("[4] View All Orders");
            System.out.println("[5] Sales and Profit Report");
            System.out.println("[0] Back");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> customerView.handleMenu();
                case 2 -> serviceItemView.handleMenu();
                case 3 -> userView.handleMenu();
                case 4 -> printOrderView.handleMenu();
                case 5 -> reportView.handleMenu();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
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
