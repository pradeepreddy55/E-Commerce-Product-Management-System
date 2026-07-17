package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.Scanner;

import db.DBConnection;

public class CustomerService {

    Scanner sc = new Scanner(System.in);

    public void addCustomer() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO customers(customer_name,email,phone) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter Customer Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Email : ");
            String email = sc.nextLine();

            System.out.print("Enter Phone : ");
            String phone = sc.nextLine();

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Added Successfully.");
            } else {
                System.out.println("Customer Not Added.");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    public void viewCustomers() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customers";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== CUSTOMER LIST ==========");

            while (rs.next()) {

                System.out.println("Customer ID   : " + rs.getInt("customer_id"));
                System.out.println("Customer Name : " + rs.getString("customer_name"));
                System.out.println("Email         : " + rs.getString("email"));
                System.out.println("Phone         : " + rs.getString("phone"));
                System.out.println("-----------------------------------");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    public void updateCustomer() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Customer ID : ");
            int customerId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Customer Name : ");
            String customerName = sc.nextLine();

            System.out.print("Enter New Email : ");
            String email = sc.nextLine();

            System.out.print("Enter New Phone : ");
            String phone = sc.nextLine();

            String sql = "UPDATE customers SET customer_name=?, email=?, phone=? WHERE customer_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customerName);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setInt(4, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Customer Updated Successfully.");

            } else {

                System.out.println("Customer ID Not Found.");

            }

            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    public void deleteCustomer() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Customer ID to Delete : ");
            int customerId = sc.nextInt();

            String sql = "DELETE FROM customers WHERE customer_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Customer Deleted Successfully.");

            } else {

                System.out.println("Customer ID Not Found.");

            }

            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    public void searchCustomer() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Customer Name : ");
            sc.nextLine();
            String customerName = sc.nextLine();

            String sql = "SELECT * FROM customers WHERE customer_name LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + customerName + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nCustomer ID   : " + rs.getInt("customer_id"));
                System.out.println("Customer Name : " + rs.getString("customer_name"));
                System.out.println("Email         : " + rs.getString("email"));
                System.out.println("Phone         : " + rs.getString("phone"));
                System.out.println("-----------------------------------");

            }

            if (!found) {

                System.out.println("Customer Not Found.");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}