package com.joysistvi.printingapp.cliview;

import com.joysistvi.printingapp.service.UserService;
import java.util.Scanner;

// CLI view for staff account management.
public class UserView {

    private final UserService userService;
    private final Scanner scanner;

    public UserView(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== STAFF ACCOUNT MANAGEMENT ===");
            System.out.println("[1] View Active Accounts");
            System.out.println("[2] Add Staff Account");
            System.out.println("[3] Update Account Role");
            System.out.println("[4] Archive Account");
            System.out.println("[0] Back");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> showTodo("View Active Accounts", "userService.getAllActiveUsers()");
                case 2 -> showTodo("Add Staff Account", "userService.createUser(username, password, role)");
                case 3 -> showTodo("Update Account Role", "userService.updateUserRole(userId, newRole)");
                case 4 -> showTodo("Archive Account", "userService.archiveUser(userId)");
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void showTodo(String featureName, String serviceCall) {
        System.out.println("\n" + featureName + " is not implemented yet.");
        System.out.println("Programmer Note: connect this menu to " + serviceCall + " after login and JDBC user CRUD are finished.");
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
