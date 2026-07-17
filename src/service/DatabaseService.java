package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import db.DBConnection;

public class DatabaseService {

    public void createTables() {

        try {

            Connection con = DBConnection.getConnection();

            Statement stmt = con.createStatement();

            // Products Table
            String productsTable = "CREATE TABLE IF NOT EXISTS products ("
                    + "product_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "product_name VARCHAR(100),"
                    + "price DOUBLE,"
                    + "stock INT"
                    + ")";

            stmt.executeUpdate(productsTable);

            // Customers Table
            String customersTable = "CREATE TABLE IF NOT EXISTS customers ("
                    + "customer_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "customer_name VARCHAR(100),"
                    + "email VARCHAR(100),"
                    + "phone VARCHAR(20)"
                    + ")";

            stmt.executeUpdate(customersTable);

            // Orders Table
            String ordersTable = "CREATE TABLE IF NOT EXISTS orders ("
                    + "order_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "customer_id INT,"
                    + "order_date DATE,"
                    + "total_amount DOUBLE,"
                    + "FOREIGN KEY(customer_id) REFERENCES customers(customer_id)"
                    + ")";

            stmt.executeUpdate(ordersTable);

            // Order Items Table
            String orderItemsTable = "CREATE TABLE IF NOT EXISTS order_items ("
                    + "item_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "order_id INT,"
                    + "product_id INT,"
                    + "quantity INT,"
                    + "price DOUBLE,"
                    + "FOREIGN KEY(order_id) REFERENCES orders(order_id),"
                    + "FOREIGN KEY(product_id) REFERENCES products(product_id)"
                    + ")";

            stmt.executeUpdate(orderItemsTable);

            System.out.println("All Tables Created Successfully.");

            stmt.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}