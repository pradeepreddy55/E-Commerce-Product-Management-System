package model;

public class Product {

    private int productId;
    private String productName;
    private double price;
    private int stock;

    // Default Constructor
    public Product() {

    }

    // Parameterized Constructor
    public Product(int productId, String productName, double price, int stock) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stock = stock;
    }

    // Getters and Setters

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Product ID : " + productId +
                "\nProduct Name : " + productName +
                "\nPrice : " + price +
                "\nStock : " + stock +
                "\n-----------------------------";
    }

}