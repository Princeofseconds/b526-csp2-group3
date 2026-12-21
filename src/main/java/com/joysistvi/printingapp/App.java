package com.joysistvi.printingapp;

import com.joysistvi.printingapp.cliview.AdminMenuView;
import com.joysistvi.printingapp.cliview.CustomerView;
import com.joysistvi.printingapp.cliview.PaymentView;
import com.joysistvi.printingapp.cliview.PrintOrderView;
import com.joysistvi.printingapp.cliview.ReportView;
import com.joysistvi.printingapp.cliview.ServiceItemView;
import com.joysistvi.printingapp.cliview.StaffMenuView;
import com.joysistvi.printingapp.cliview.UserView;
import com.joysistvi.printingapp.config.DbConnection;
import com.joysistvi.printingapp.repository.CustomerRepository;
import com.joysistvi.printingapp.repository.CustomerRepositoryImpl;
import com.joysistvi.printingapp.repository.PaymentRepository;
import com.joysistvi.printingapp.repository.PaymentRepositoryImpl;
import com.joysistvi.printingapp.repository.PrintOrderRepository;
import com.joysistvi.printingapp.repository.PrintOrderRepositoryImpl;
import com.joysistvi.printingapp.repository.ServiceItemRepository;
import com.joysistvi.printingapp.repository.ServiceItemRepositoryImpl;
import com.joysistvi.printingapp.repository.UserRepository;
import com.joysistvi.printingapp.repository.UserRepositoryImpl;
import com.joysistvi.printingapp.service.CustomerService;
import com.joysistvi.printingapp.service.CustomerServiceImpl;
import com.joysistvi.printingapp.service.PaymentService;
import com.joysistvi.printingapp.service.PaymentServiceImpl;
import com.joysistvi.printingapp.service.PrintOrderService;
import com.joysistvi.printingapp.service.PrintOrderServiceImpl;
import com.joysistvi.printingapp.service.ServiceItemService;
import com.joysistvi.printingapp.service.ServiceItemServiceImpl;
import com.joysistvi.printingapp.service.UserService;
import com.joysistvi.printingapp.service.UserServiceImpl;
import java.util.Scanner;

// Starting point of the application.
// Programmer note: this version is a compilable skeleton. The menus can be previewed,
// while the real JDBC database operations are intentionally marked as TODO.
public class App {

    private final AdminMenuView adminMenuView;
    private final StaffMenuView staffMenuView;
    private final Scanner scanner;

    public App(AdminMenuView adminMenuView, StaffMenuView staffMenuView, Scanner scanner) {
        this.adminMenuView = adminMenuView;
        this.staffMenuView = staffMenuView;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DbConnection db = new DbConnection();

        UserRepository userRepository = new UserRepositoryImpl(db);
        CustomerRepository customerRepository = new CustomerRepositoryImpl(db);
        ServiceItemRepository serviceItemRepository = new ServiceItemRepositoryImpl(db);
        PrintOrderRepository printOrderRepository = new PrintOrderRepositoryImpl(db);
        PaymentRepository paymentRepository = new PaymentRepositoryImpl(db);

        UserService userService = new UserServiceImpl(userRepository);
        CustomerService customerService = new CustomerServiceImpl(customerRepository);
        ServiceItemService serviceItemService = new ServiceItemServiceImpl(serviceItemRepository);
        PrintOrderService printOrderService = new PrintOrderServiceImpl(
                printOrderRepository, customerRepository, serviceItemRepository);
        PaymentService paymentService = new PaymentServiceImpl(paymentRepository, printOrderRepository);

        CustomerView customerView = new CustomerView(customerService, scanner);
        ServiceItemView serviceItemView = new ServiceItemView(serviceItemService, scanner);
        UserView userView = new UserView(userService, scanner);
        PrintOrderView printOrderView = new PrintOrderView(printOrderService, scanner);
        PaymentView paymentView = new PaymentView(paymentService, scanner);
        ReportView reportView = new ReportView(printOrderService, paymentService, scanner);

        AdminMenuView adminMenuView = new AdminMenuView(
                customerView, serviceItemView, userView, printOrderView, reportView, scanner);
        StaffMenuView staffMenuView = new StaffMenuView(
                customerView, printOrderView, paymentView, scanner);

        App app = new App(adminMenuView, staffMenuView, scanner);
        app.start();
        System.out.println("Thank you for using the Digital Printing Order and Costing System.");
    }

    private void start() {
        while (true) {
            System.out.println("\n==============================================");
            System.out.println(" DIGITAL PRINTING ORDER AND COSTING SYSTEM");
            System.out.println("==============================================");
            System.out.println("Starter skeleton version");
            System.out.println("Database login is not implemented yet, so these are menu previews.");
            System.out.println("[1] Preview Owner/Admin Menu");
            System.out.println("[2] Preview Staff Menu");
            System.out.println("[0] Exit");

            int choice = promptForInt("Enter choice: ");
            switch (choice) {
                case 1 -> adminMenuView.handleMenu();
                case 2 -> staffMenuView.handleMenu();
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
