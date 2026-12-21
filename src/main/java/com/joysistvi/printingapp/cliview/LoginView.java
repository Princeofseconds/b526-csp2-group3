package com.joysistvi.printingapp.cliview;

import com.joysistvi.printingapp.model.User;
import com.joysistvi.printingapp.service.UserService;
import java.util.Scanner;

// CLI view for login.
// Programmer note: this is not used yet because the skeleton uses menu previews.
public class LoginView {

    private final UserService userService;
    private final Scanner scanner;

    public LoginView(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    public User promptLogin() {
        System.out.println("\n=== LOGIN ===");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        // TODO: Hide or mask password input if the instructor requires it.
        return userService.login(username, password);
    }
}
