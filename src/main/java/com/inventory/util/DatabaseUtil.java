package com.inventory.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtil {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/inventory_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private static final String USER = "root";
    private static final String PASSWORD = "12345678";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
                Statement stmt = conn.createStatement()) {

            String createRolesTable = """
                    CREATE TABLE IF NOT EXISTS roles (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(50) UNIQUE NOT NULL
                    )
                    """;

            String insertDefaultRoles = """
                    INSERT INTO roles (name)
                    SELECT * FROM (SELECT 'admin' UNION ALL SELECT 'manager' UNION ALL SELECT 'staff') AS default_roles(name)
                    WHERE NOT EXISTS (SELECT 1 FROM roles)
                    """;

            String createUsersTable = """
                    CREATE TABLE IF NOT EXISTS users (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(150) NOT NULL,
                        email VARCHAR(150) NOT NULL UNIQUE,
                        password VARCHAR(255) NOT NULL,
                        role_id INT,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        FOREIGN KEY (role_id) REFERENCES roles(id)
                    )
                    """;

            String createCategoriesTable = """
                    CREATE TABLE IF NOT EXISTS categories (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL UNIQUE,
                        description TEXT
                    )
                    """;

            String createSuppliersTable = """
                    CREATE TABLE IF NOT EXISTS suppliers (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(150) NOT NULL,
                        contact_person VARCHAR(100),
                        phone VARCHAR(20),
                        email VARCHAR(150),
                        address TEXT
                    )
                    """;

            String createProductsTable = """
                    CREATE TABLE IF NOT EXISTS products (
                        id VARCHAR(36) PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        price DOUBLE NOT NULL,
                        quantity INT NOT NULL,
                        user_id INT NOT NULL,
                        category_id INT,
                        supplier_id INT,
                        low_stock_threshold INT DEFAULT 10,
                        alert_enabled BOOLEAN DEFAULT TRUE,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        FOREIGN KEY (user_id) REFERENCES users(id),
                        FOREIGN KEY (category_id) REFERENCES categories(id),
                        FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
                    )
                    """;

            String createCustomersTable = """
                    CREATE TABLE IF NOT EXISTS customers (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(150) NOT NULL,
                        phone VARCHAR(20),
                        email VARCHAR(150),
                        address TEXT,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                    """;

            String createPurchasesTable = """
                    CREATE TABLE IF NOT EXISTS purchases (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        product_id VARCHAR(36) NOT NULL,
                        supplier_id INT,
                        quantity INT NOT NULL,
                        purchase_price DOUBLE NOT NULL,
                        purchased_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        FOREIGN KEY (product_id) REFERENCES products(id),
                        FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
                    )
                    """;

            String createSalesTable = """
                    CREATE TABLE IF NOT EXISTS sales (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        product_id VARCHAR(36) NOT NULL,
                        quantity INT NOT NULL,
                        selling_price DOUBLE NOT NULL,
                        total_amount DOUBLE NOT NULL,
                        customer_id INT,
                        user_id INT,
                        sold_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        FOREIGN KEY (product_id) REFERENCES products(id),
                        FOREIGN KEY (customer_id) REFERENCES customers(id),
                        FOREIGN KEY (user_id) REFERENCES users(id)
                    )
                    """;

            String createStockLogsTable = """
                    CREATE TABLE IF NOT EXISTS stock_logs (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        product_id VARCHAR(36),
                        old_quantity INT,
                        new_quantity INT,
                        change_type ENUM('ADD', 'REMOVE', 'UPDATE'),
                        changed_by INT,
                        changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        FOREIGN KEY (product_id) REFERENCES products(id),
                        FOREIGN KEY (changed_by) REFERENCES users(id)
                    )
                    """;

            String createNotificationsTable = """
                    CREATE TABLE IF NOT EXISTS notifications (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        user_id INT,
                        product_id VARCHAR(36),
                        message VARCHAR(255),
                        is_read BOOLEAN DEFAULT FALSE,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        FOREIGN KEY (user_id) REFERENCES users(id),
                        FOREIGN KEY (product_id) REFERENCES products(id)
                    )
                    """;

            stmt.execute(createRolesTable);
            stmt.execute(createUsersTable);
            stmt.execute(createCategoriesTable);
            stmt.execute(createSuppliersTable);
            stmt.execute(createProductsTable);
            stmt.execute(createCustomersTable);
            stmt.execute(createPurchasesTable);
            stmt.execute(createSalesTable);
            stmt.execute(createStockLogsTable);
            stmt.execute(createNotificationsTable);
            stmt.execute(insertDefaultRoles);

            // Create default test user: vipin (vp@gmail / 12345678)
            createDefaultTestUser();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Creates a default test user for easy login
     * Email: vp@gmail
     * Name: vipin
     * Password: 12345678
     */
    private static void createDefaultTestUser() {
        try {
            // Wait a moment to ensure all tables are committed
            Thread.sleep(100);

            com.inventory.dao.UserDAO userDAO = new com.inventory.dao.UserDAO();
            boolean success = userDAO.createDefaultTestUser();

            if (!success) {
                System.err.println("Warning: Could not create default test user. You may need to create it manually.");
                System.err.println(
                        "Run this SQL: INSERT INTO users (name, email, password) VALUES ('vipin', 'vp@gmail', '12345678');");
            }
        } catch (Exception e) {
            System.err.println("Error creating default test user: " + e.getMessage());
            e.printStackTrace();
        }
    }
}