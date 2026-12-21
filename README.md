# Digital Printing Order and Costing System

Capstone 2 Group 3 Java database project.

## 1. Project Status

This repository currently contains a **compilable starter skeleton/framework**.

Already included:

- Capstone-style project structure
- Java model, repository, service, CLI view, and config layers
- Beginner-friendly comments and programmer notes
- Admin and staff menu previews
- Working total, balance, and estimated-profit computation demos
- MySQL/MariaDB database schema
- README instructions, scope, limitations, and future improvements

Not implemented yet:

- Real JDBC CRUD operations
- Real login and password hashing
- Real database-backed order creation and payment recording
- Real sales/profit reports

The placeholder methods are intentional. They are marked with `Programmer Note` or `TODO` comments so the group knows where to continue.

---

## 2. System Idea

The **Digital Printing Order and Costing System** is for a small printing shop that accepts orders for products such as:

- T-shirts
- Mugs
- Stickers
- Other printed items

The system records the customer, order, payment, and order status. It also computes:

- Total amount
- Remaining balance
- Estimated cost
- Estimated profit

### Background / Rationale

Small printing shops often record orders and compute prices manually. This can cause inconsistent pricing, calculation errors, misplaced order records, and difficulty tracking pending or completed jobs. A database-driven system helps organize orders, improve costing accuracy, speed up transactions, and provide reliable sales and order records.

---

## 3. Users and Permissions

### Owner / Admin

Can:

- Manage customers
- Manage services, prices, and costs
- Manage staff accounts
- View all orders
- View sales and profit reports

Cannot:

- Edit designs inside the system
- Directly control printing machines

### Staff

Can:

- Add or search customers
- Create orders
- Record payments
- Update order status
- Search orders

Cannot:

- Change service prices or costs
- Delete records
- View profit reports

### Customer

- Does not log in to the system.

---

## 4. Main Planned Features

- Customer record management
- Printing service and price management
- Order creation and status tracking
- Automatic total and balance computation
- Down payment and full payment recording
- Order statuses: `PENDING`, `PRINTING`, `READY`, `CLAIMED`
- Staff account management
- Owner/admin sales and profit reports
- Search and filtering of customers, services, and orders

---

## 5. Core Formulas

```text
Total Amount = Unit Price × Quantity
Balance = Total Amount − Payment
Estimated Profit = (Unit Price − Unit Cost) × Quantity
```

Example:

```text
Unit price: PHP 200.00
Unit cost: PHP 130.00
Quantity: 10
Down payment: PHP 1,000.00

Total Amount = 200 × 10 = PHP 2,000.00
Balance = 2,000 − 1,000 = PHP 1,000.00
Estimated Profit = (200 − 130) × 10 = PHP 700.00
```

---

## 6. Technology Used

- Java 17 or higher
- Maven project structure
- JDBC
- MySQL/MariaDB through XAMPP
- IntelliJ IDEA
- jBCrypt dependency reserved for password hashing

---

## 7. Project Structure

```text
b526-csp2-group3/
│
├── database/
│   └── schema.sql
│
├── src/main/java/com/joysistvi/printingapp/
│   ├── App.java
│   │
│   ├── cliview/
│   │   ├── LoginView.java
│   │   ├── AdminMenuView.java
│   │   ├── StaffMenuView.java
│   │   ├── CustomerView.java
│   │   ├── ServiceItemView.java
│   │   ├── PrintOrderView.java
│   │   ├── PaymentView.java
│   │   ├── ReportView.java
│   │   └── UserView.java
│   │
│   ├── config/
│   │   └── DbConnection.java
│   │
│   ├── model/
│   │   ├── User.java
│   │   ├── Customer.java
│   │   ├── ServiceItem.java
│   │   ├── PrintOrder.java
│   │   └── Payment.java
│   │
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── UserRepositoryImpl.java
│   │   ├── CustomerRepository.java
│   │   ├── CustomerRepositoryImpl.java
│   │   ├── ServiceItemRepository.java
│   │   ├── ServiceItemRepositoryImpl.java
│   │   ├── PrintOrderRepository.java
│   │   ├── PrintOrderRepositoryImpl.java
│   │   ├── PaymentRepository.java
│   │   └── PaymentRepositoryImpl.java
│   │
│   └── service/
│       ├── UserService.java
│       ├── UserServiceImpl.java
│       ├── CustomerService.java
│       ├── CustomerServiceImpl.java
│       ├── ServiceItemService.java
│       ├── ServiceItemServiceImpl.java
│       ├── PrintOrderService.java
│       ├── PrintOrderServiceImpl.java
│       ├── PaymentService.java
│       └── PaymentServiceImpl.java
│
├── .gitignore
├── pom.xml
└── README.md
```

---

## 8. Meaning of Each Layer

### `model`

Represents the data or records used by the system.

Examples:

- `Customer`
- `ServiceItem`
- `PrintOrder`
- `Payment`
- `User`

### `repository`

Contains database access code. This is where `SELECT`, `INSERT`, `UPDATE`, and `DELETE` JDBC statements should be written.

### `service`

Contains validation and business rules.

Examples:

- Check if quantity is valid
- Compute total amount
- Compute balance
- Compute estimated profit
- Validate order status

### `cliview`

Contains console menus and user input/output.

### `config`

Contains the database connection settings.

### `App.java`

Starts the program and connects the layers together.

---

## 9. How to Open in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Select **Open**.
3. Choose the folder:

   ```text
   Documents/Capstone Project 2/b526-csp2-group3
   ```

4. Wait for IntelliJ to load the Maven project.
5. Make sure the project uses Java 17 or higher.
6. Open:

   ```text
   src/main/java/com/joysistvi/printingapp/App.java
   ```

7. Run the `main` method.

---

## 10. Database Setup

The app uses the database name:

```text
printing_db
```

### Using XAMPP and phpMyAdmin

1. Open XAMPP.
2. Start **MySQL**.
3. Open phpMyAdmin in the browser.
4. Go to the SQL tab.
5. Open this file:

   ```text
   database/schema.sql
   ```

6. Copy and run the SQL statements.
7. Confirm that the database `printing_db` was created.
8. Confirm that these tables exist:
   - `users`
   - `customers`
   - `service_items`
   - `print_orders`
   - `payments`

### Database connection settings

The connection settings are in:

```text
src/main/java/com/joysistvi/printingapp/config/DbConnection.java
```

Current default settings:

```java
URL = jdbc:mysql://localhost:3306/printing_db
USERNAME = root
PASSWORD = ""
```

Adjust these only if your XAMPP/MySQL setup uses different credentials.

---

## 11. How to Use the Current Skeleton

After running `App.java`, the program shows two menu previews:

1. Owner/Admin menu
2. Staff menu

The real login is not implemented yet, so these menus are previews.

### Useful working demos

Even without the database, you can already test computation logic:

- Go to **Order Management**
- Choose **Try Cost Computation Demo**

This tests:

- Total amount
- Remaining balance
- Estimated profit

You can also test the balance computation in **Payment Management**.

---

## 12. Scope of the System

This system is intended for one small printing shop.

It covers:

- Customer records
- Printing service records
- Service prices and estimated costs
- Customer orders
- Order statuses
- Down payments and balance payments
- Staff and owner accounts
- Sales and estimated profit reports
- Basic search and record filtering

---

## 13. Limitations of the System

This system does not include:

- Online customer ordering
- Online payment processing
- Real-time delivery tracking
- Image editing or layout design tools
- Direct printer/machine control
- Barcode or POS hardware integration
- Advanced accounting or payroll
- SMS or email notifications by default

The system only records payment information; it does not process real payments.

---

## 14. Programmer Notes

### Important implementation notes

1. Use `PreparedStatement` for all JDBC queries.
2. Do not concatenate user input directly into SQL strings.
3. Use `BigDecimal` for money values.
4. Never store plaintext passwords.
5. Use BCrypt when implementing user passwords.
6. Staff should not be allowed to change prices or view profit.
7. Owner/admin is the only user type allowed to manage prices, costs, and staff accounts.
8. Payment recording and balance updating should ideally happen in one database transaction.
9. Keep the SQL layer inside repository classes.
10. Keep computations and validation inside service classes.
11. Keep menus and user input inside CLI view classes.

### Suggested implementation order

1. Create the database using `database/schema.sql`.
2. Implement `CustomerRepositoryImpl`.
3. Implement customer menu input/output.
4. Implement `ServiceItemRepositoryImpl`.
5. Implement service/price management.
6. Implement BCrypt user creation and login.
7. Replace menu preview with real role-based login.
8. Implement order creation.
9. Implement payment recording and balance updating.
10. Implement order status updates.
11. Implement owner sales and profit reports.
12. Test all admin and staff permissions.

### Naming notes

- `ServiceItem` means one printing service/price option. This avoids confusion with the `service` package.
- `PrintOrder` means one customer order. This avoids confusion with the SQL keyword `ORDER`.

---

## 15. Sample Order Workflow

1. Staff logs in.
2. Staff searches for or adds the customer.
3. Staff selects the service item.
4. Staff enters the quantity.
5. System computes the total amount.
6. Customer gives a down payment.
7. System computes the remaining balance.
8. Order is saved as `PENDING`.
9. Staff updates it to `PRINTING` while being produced.
10. Staff updates it to `READY` when finished.
11. Customer pays the remaining balance.
12. Staff marks it as `CLAIMED`.
13. Owner can view sales and estimated profit reports.

---

## 16. Future Improvements

Possible future features:

- Online customer ordering portal
- Receipt printing
- Sales graph or dashboard
- Inventory of printing materials
- Email or SMS notifications
- File upload for customer design files
- Discounts and promo pricing
- Rush-order additional fees
- Partial refund records
- Audit logs for staff actions
- Better password masking in the console
- Database transactions for payment and order updates
- Export reports to CSV or PDF

---

## 17. Group Reminder

The current version is a **starting framework**, not the final system. The group should implement and understand the JDBC methods step by step before submitting the final project.
