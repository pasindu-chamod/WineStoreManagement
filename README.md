# 🍷 Wine Store Management System

A desktop **Information Management System** built for commercial wine store operations. Developed in **Java Swing** with a **MySQL** backend, it handles staff login, wine inventory, stock alerts, customer registration (age-verified), and point-of-sale transactions — all wrapped in a sleek dark-themed UI.

## Features

- **Staff Login** – Secure login screen to control access to the system.
- **Main Dashboard** – Central hub for navigating between all modules.
- **Wine Inventory Management** – Add, update, search, and manage the wine collection (type, country, price, description, etc.).
- **Stock Alerts** – Live inventory overview with total wine count, low-stock, and out-of-stock warnings, plus total stock value.
- **Customer Management** – Register customers with 18+/21+ age verification.
- **Sales Point (POS)** – Search wines, build a cart, calculate totals, and process sales with payment method selection.

## Tech Stack

- **Language:** Java 17
- **UI:** Java Swing (custom dark/wine-themed design)
- **Database:** MySQL (via JDBC — `com.mysql.cj.jdbc.Driver`)
- **Build/IDE:** Apache NetBeans (Ant-based build)

## Project Structure

```
WineStoreManagement/
├── src/
│   ├── Login.java               # Staff login screen
│   ├── MainDashboard.java       # Main navigation dashboard
│   ├── WineManagement.java      # Wine inventory CRUD
│   ├── Inventory.java           # Stock levels & alerts
│   ├── CustomerManagement.java  # Customer registration (age-verified)
│   ├── SalesPoint.java          # Point-of-sale / checkout
│   └── DatabaseConnection.java  # MySQL connection handler
├── nbproject/                   # NetBeans project configuration
├── build.xml                    # Ant build script
└── manifest.mf
```

## Getting Started

### Prerequisites

- JDK 17+
- MySQL Server
- Apache NetBeans (recommended) or Ant

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/<your-username>/WineStoreManagement.git
   ```

2. **Create the database**
   Create a MySQL database named `wine_store` and set up the required tables (wines, customers, sales, etc.) to match the fields used in each module.

3. **Configure the database connection**
   Open `src/DatabaseConnection.java` and update your MySQL credentials:
   ```java
   con = DriverManager.getConnection(
       "jdbc:mysql://localhost:3306/wine_store",
       "root",
       "your_password_here"
   );
   ```

4. **Add the MySQL JDBC driver**
   Ensure the MySQL Connector/J `.jar` is on the project's classpath (add it via NetBeans project properties, or `javac.classpath` in `nbproject/project.properties`).

5. **Run the project**
   - Open the project in NetBeans and run it, **or**
   - Build and run via Ant:
     ```bash
     ant run
     ```
   The application starts from the `Login` class.

## License

See the [LICENSE](LICENSE) file for details.
