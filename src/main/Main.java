package main;

import java.util.Scanner;

import service.CustomerService;
import service.DatabaseService;
import service.OrderService;
import service.ProductService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DatabaseService databaseService = new DatabaseService();
        databaseService.createTables();

        ProductService productService = new ProductService();
        CustomerService customerService = new CustomerService();
        OrderService orderService = new OrderService();

        int choice;
        int subChoice;

        do {

            System.out.println("\n==========================================");
            System.out.println(" E-COMMERCE PRODUCT MANAGEMENT SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Product Module");
            System.out.println("2. Customer Module");
            System.out.println("3. Shopping Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Track Orders");
            System.out.println("6. Reports");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    do {

                        System.out.println("\n------ PRODUCT MODULE ------");
                        System.out.println("1. Add Product");
                        System.out.println("2. View Products");
                        System.out.println("3. Update Product");
                        System.out.println("4. Delete Product");
                        System.out.println("5. Search Product");
                        System.out.println("6. Back");
                        System.out.print("Enter Choice : ");

                        subChoice = sc.nextInt();

                        switch (subChoice) {

                            case 1:
                                productService.addProduct();
                                break;

                            case 2:
                                productService.viewProducts();
                                break;

                            case 3:
                                productService.updateProduct();
                                break;

                            case 4:
                                productService.deleteProduct();
                                break;

                            case 5:
                                productService.searchProduct();
                                break;

                            case 6:
                                break;

                            default:
                                System.out.println("Invalid Choice");

                        }

                    } while (subChoice != 6);

                    break;

                case 2:

                    do {

                        System.out.println("\n------ CUSTOMER MODULE ------");
                        System.out.println("1. Add Customer");
                        System.out.println("2. View Customers");
                        System.out.println("3. Update Customer");
                        System.out.println("4. Delete Customer");
                        System.out.println("5. Search Customer");
                        System.out.println("6. Back");
                        System.out.print("Enter Choice : ");

                        subChoice = sc.nextInt();

                        switch (subChoice) {

                            case 1:
                                customerService.addCustomer();
                                break;

                            case 2:
                                customerService.viewCustomers();
                                break;

                            case 3:
                                customerService.updateCustomer();
                                break;

                            case 4:
                                customerService.deleteCustomer();
                                break;

                            case 5:
                                customerService.searchCustomer();
                                break;

                            case 6:
                                break;

                            default:
                                System.out.println("Invalid Choice");

                        }

                    } while (subChoice != 6);

                    break;

                case 3:

                    do {

                        System.out.println("\n------ SHOPPING CART ------");
                        System.out.println("1. Add To Cart");
                        System.out.println("2. View Cart");
                        System.out.println("3. Back");
                        System.out.print("Enter Choice : ");

                        subChoice = sc.nextInt();

                        switch (subChoice) {

                            case 1:
                                orderService.addToCart();
                                break;

                            case 2:
                                orderService.viewCart();
                                break;

                            case 3:
                                break;

                            default:
                                System.out.println("Invalid Choice");

                        }

                    } while (subChoice != 3);

                    break;

                case 4:

                    orderService.placeOrder();
                    break;

                case 5:

                    orderService.trackOrders();
                    break;

                case 6:

                    do {

                        System.out.println("\n------ REPORTS ------");
                        System.out.println("1. Total Sales");
                        System.out.println("2. Low Stock Products");
                        System.out.println("3. Top Selling Products");
                        System.out.println("4. Customer Order Count");
                        System.out.println("5. Back");
                        System.out.print("Enter Choice : ");

                        subChoice = sc.nextInt();

                        switch (subChoice) {

                            case 1:
                                orderService.totalSales();
                                break;

                            case 2:
                                orderService.lowStockProducts();
                                break;

                            case 3:
                                orderService.topSellingProducts();
                                break;

                            case 4:
                                orderService.customerOrderCount();
                                break;

                            case 5:
                                break;

                            default:
                                System.out.println("Invalid Choice");

                        }

                    } while (subChoice != 5);

                    break;

                case 7:

                    System.out.println("\nThank You...");
                    System.out.println("Exiting Application...");
                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while (choice != 7);

        sc.close();

    }

}