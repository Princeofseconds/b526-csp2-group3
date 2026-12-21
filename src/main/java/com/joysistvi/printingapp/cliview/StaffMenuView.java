package com.joysistvi.printingapp.cliview;

import java.util.Scanner;

// CLI view for the staff menu.
public class StaffMenuView {

    private final CustomerView customerView;
    private final PrintOrderView printOrderView;
    private final PaymentView paymentView;
    private final Scanner scanner;

    public StaffMenuView(CustomerView customerView, PrintOrderView printOrderView,
                         PaymentView paymentView, Scanner scanner) {
        this.customerView = customerView;
        this.printOrderView = printOrderView;
        this.paymentView = paymentView;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n------------- STAFF MENU -------------");
            System.out.println("[1] Customer Records");
            System.out.println("[2] Orders");
            System.out.println("[3] Record Payment");
            System.out.println("[0] Back");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> customerView.handleMenu();
                case 2 -> printOrderView.handleMenu();
                case 3 -> paymentView.handleMenu();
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
