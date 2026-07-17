package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.Scanner;

import db.DBConnection;

public class ProductService {

    Scanner sc = new Scanner(System.in);

    public void addProduct() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO products(product_name, price, stock) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter Product Name : ");
            String productName = sc.nextLine();

            System.out.print("Enter Product Price : ");
            double price = sc.nextDouble();

            System.out.print("Enter Product Stock : ");
            int stock = sc.nextInt();

            ps.setString(1, productName);
            ps.setDouble(2, price);
            ps.setInt(3, stock);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Added Successfully.");
            } else {
                System.out.println("Product Not Added.");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    public void viewProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== PRODUCT LIST ==========");

            while (rs.next()) {

                System.out.println("Product ID   : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Price        : " + rs.getDouble("price"));
                System.out.println("Stock        : " + rs.getInt("stock"));
                System.out.println("----------------------------------");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    public void updateProduct() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID : ");
            int productId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Product Name : ");
            String productName = sc.nextLine();

            System.out.print("Enter New Price : ");
            double price = sc.nextDouble();

            System.out.print("Enter New Stock : ");
            int stock = sc.nextInt();

            String sql = "UPDATE products SET product_name=?, price=?, stock=? WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, productName);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.setInt(4, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Updated Successfully.");
            } else {
                System.out.println("Product ID Not Found.");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void deleteProduct() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID to Delete : ");
            int productId = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Product Deleted Successfully.");

            } else {

                System.out.println("Product ID Not Found.");

            }

            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }



    public void searchProduct() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product Name : ");
            sc.nextLine(); // Clears the buffer if needed
            String productName = sc.nextLine();

            String sql = "SELECT * FROM products WHERE product_name LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + productName + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nProduct ID   : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Price        : " + rs.getDouble("price"));
                System.out.println("Stock        : " + rs.getInt("stock"));
                System.out.println("----------------------------------");

            }

            if (!found) {

                System.out.println("Product Not Found.");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}