package service;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Scanner;
import java.sql.Date;
import java.sql.Statement;

import db.DBConnection;
import model.OrderItem;

public class OrderService {

    Scanner sc = new Scanner(System.in);

    ArrayList<OrderItem> cart = new ArrayList<>();


    public void addToCart() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID : ");
            int productId = sc.nextInt();

            System.out.print("Enter Quantity : ");
            int quantity = sc.nextInt();

            String sql = "SELECT * FROM products WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String productName = rs.getString("product_name");
                double price = rs.getDouble("price");
                int stock = rs.getInt("stock");

                if (quantity > stock) {

                    System.out.println("Stock Not Available.");

                } else {

                    OrderItem item = new OrderItem(productId, productName, quantity, price);

                    cart.add(item);

                    System.out.println("Product Added To Cart Successfully.");

                }

            } else {

                System.out.println("Product Not Found.");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public void viewCart() {

        double total = 0;

        System.out.println("\n========== SHOPPING CART ==========");

        for (OrderItem item : cart) {

            System.out.println("Product ID   : " + item.getProductId());
            System.out.println("Product Name : " + item.getProductName());
            System.out.println("Quantity     : " + item.getQuantity());
            System.out.println("Price        : " + item.getPrice());

            double amount = item.getQuantity() * item.getPrice();

            System.out.println("Amount       : " + amount);

            System.out.println("--------------------------------");

            total += amount;

        }

        System.out.println("Total Amount : " + total);

    }


    public void placeOrder() {

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            // Start Transaction
            con.setAutoCommit(false);

            System.out.print("Enter Customer ID : ");
            int customerId = sc.nextInt();

            // Calculate Total Amount
            double totalAmount = 0;

            for (OrderItem item : cart) {

                totalAmount += item.getQuantity() * item.getPrice();

            }

            // Insert into Orders Table
            String orderSql = "INSERT INTO orders(customer_id, order_date, total_amount) VALUES (?, ?, ?)";

            PreparedStatement orderPs = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);

            orderPs.setInt(1, customerId);
            orderPs.setDate(2, new Date(System.currentTimeMillis()));
            orderPs.setDouble(3, totalAmount);

            orderPs.executeUpdate();

            // Get Generated Order ID
            ResultSet rs = orderPs.getGeneratedKeys();

            int orderId = 0;

            if (rs.next()) {

                orderId = rs.getInt(1);

            }

            // Batch Insert into order_items
            String itemSql = "INSERT INTO order_items(order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";

            PreparedStatement itemPs = con.prepareStatement(itemSql);

            // Update Product Stock
            String stockSql = "UPDATE products SET stock = stock - ? WHERE product_id = ?";

            PreparedStatement stockPs = con.prepareStatement(stockSql);

            for (OrderItem item : cart) {

                // Batch Insert
                itemPs.setInt(1, orderId);
                itemPs.setInt(2, item.getProductId());
                itemPs.setInt(3, item.getQuantity());
                itemPs.setDouble(4, item.getPrice());

                itemPs.addBatch();

                // Update Stock
                stockPs.setInt(1, item.getQuantity());
                stockPs.setInt(2, item.getProductId());

                stockPs.addBatch();

            }

            // Execute Batch
            itemPs.executeBatch();
            stockPs.executeBatch();

            // Commit Transaction
            con.commit();

            System.out.println("=================================");
            System.out.println("Order Placed Successfully.");
            System.out.println("Order ID : " + orderId);
            System.out.println("Total Amount : " + totalAmount);
            System.out.println("=================================");

            // Clear Cart
            cart.clear();

            rs.close();
            orderPs.close();
            itemPs.close();
            stockPs.close();
            con.close();

        } catch (Exception e) {

            try {

                if (con != null) {

                    con.rollback();

                    System.out.println("Transaction Rolled Back.");

                }

            } catch (Exception ex) {

                ex.printStackTrace();

            }

            e.printStackTrace();

        }

    }


    public void trackOrders() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT o.order_id, c.customer_name, p.product_name, " +
                            "oi.quantity, oi.price, o.total_amount, o.order_date " +
                            "FROM orders o " +
                            "JOIN customers c ON o.customer_id = c.customer_id " +
                            "JOIN order_items oi ON o.order_id = oi.order_id " +
                            "JOIN products p ON oi.product_id = p.product_id " +
                            "ORDER BY o.order_id";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== ORDER DETAILS ==========\n");

            while (rs.next()) {

                System.out.println("Order ID      : " + rs.getInt("order_id"));
                System.out.println("Customer Name : " + rs.getString("customer_name"));
                System.out.println("Product Name  : " + rs.getString("product_name"));
                System.out.println("Quantity      : " + rs.getInt("quantity"));
                System.out.println("Price         : " + rs.getDouble("price"));
                System.out.println("Total Amount  : " + rs.getDouble("total_amount"));
                System.out.println("Order Date    : " + rs.getDate("order_date"));

                System.out.println("-----------------------------------------");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public void totalSales() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT SUM(total_amount) AS total_sales FROM orders";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("========== TOTAL SALES ==========");

                System.out.println("Total Sales : " + rs.getDouble("total_sales"));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public void lowStockProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products WHERE stock < 5";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("========== LOW STOCK PRODUCTS ==========");

            while (rs.next()) {

                System.out.println("Product ID   : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Price        : " + rs.getDouble("price"));
                System.out.println("Stock        : " + rs.getInt("stock"));

                System.out.println("----------------------------");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }


    public void topSellingProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT p.product_name, SUM(oi.quantity) AS total_sold "
                    + "FROM order_items oi "
                    + "JOIN products p ON oi.product_id = p.product_id "
                    + "GROUP BY p.product_name "
                    + "ORDER BY total_sold DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("========== TOP SELLING PRODUCTS ==========");

            while (rs.next()) {

                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Total Sold   : " + rs.getInt("total_sold"));
                System.out.println("----------------------------");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public void customerOrderCount() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT c.customer_name, COUNT(o.order_id) AS total_orders "
                    + "FROM customers c "
                    + "JOIN orders o ON c.customer_id = o.customer_id "
                    + "GROUP BY c.customer_name";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("========== CUSTOMER ORDER COUNT ==========");

            while (rs.next()) {

                System.out.println("Customer Name : " + rs.getString("customer_name"));
                System.out.println("Total Orders  : " + rs.getInt("total_orders"));
                System.out.println("----------------------------");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }




}


