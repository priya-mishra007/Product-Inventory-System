public class Product {
    private int id;
    private String name;
    private double price;
    private int stockQuantity;

    // Constructor
    public Product(int id, String name, double price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    // Increase stock method
    public void increaseStock(int amount) {
        if (amount > 0) {
            this.stockQuantity += amount;
            System.out.println("✓ Stock increased successfully! New stock: " + this.stockQuantity);
        } else {
            System.out.println("✗ Error: Amount must be positive!");
        }
    }

    // Decrease stock method with validation
    public void decreaseStock(int amount) {
        if (amount <= 0) {
            System.out.println("✗ Error: Amount must be positive!");
            return;
        }

        if (this.stockQuantity - amount < 0) {
            System.out.println("✗ Error: Cannot decrease stock below zero!");
            System.out.println("  Current stock: " + this.stockQuantity + ", Requested: " + amount);
            return;
        }

        this.stockQuantity -= amount;
        System.out.println("✓ Stock decreased successfully! New stock: " + this.stockQuantity);
    }

    // Display product details
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-15s | Price: ₹%.2f | Stock: %d",
                id, name, price, stockQuantity);
    }
}
