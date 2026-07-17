package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Pradeep@123";   // Change if your MySQL password is different

    private static final String DATABASE_NAME = "ecommerce_db";
    public static Connection getConnection() {
        Connection con = null;
        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Connect to MySQL
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            // Create Database if it doesn't exist
            Statement stmt = con.createStatement();
            String sql = "CREATE DATABASE IF NOT EXISTS " + DATABASE_NAME;
            stmt.executeUpdate(sql);
            stmt.close();
            con.close();
            // Connect to ecommerce_db
            con = DriverManager.getConnection(
                    URL + DATABASE_NAME,
                    USERNAME,
                    PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("Driver Not Found.");
        } catch (SQLException e) {
            System.out.println("Database Connection Failed.");
            e.printStackTrace();
        }

        return con;
    }

}