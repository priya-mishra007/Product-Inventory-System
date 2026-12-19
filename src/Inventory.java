import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> products;

    // Constructor
    public Inventory() {
        this.products = new ArrayList<>();
    }

    // Add a new product to inventory
    public void addProduct(Product product) {
        // Check if product with same ID already exists
        for (Product p : products) {
            if (p.getId() == product.getId()) {
                System.out.println("✗ Error: Product with ID " + product.getId() + " already exists!");
                return;
            }
        }
        products.add(product);
        System.out.println("✓ Product added successfully!");
    }

    // Find product by ID
    public Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null; // Product not found
    }

    // List all products
    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("\n📦 Inventory is empty! No products to display.");
            return;
        }

        System.out.println();
        System.out.println("║                     PRODUCT INVENTORY                            ║");
        System.out.println();

        for (Product product : products) {
            System.out.println("  " + product.toString());
        }
        System.out.println("\n  Total Products: " + products.size());
        System.out.println("─────────────────────────────────────────────────────────────────");
    }

    // Get total number of products
    public int getProductCount() {
        return products.size();
    }

    // Optional: Low stock alert method (for stretch goal)
    public void lowStockAlert(int threshold) {
        System.out.println("\n⚠️  LOW STOCK ALERT (Threshold: " + threshold + ")");
        System.out.println("─────────────────────────────────────────────────────────────────");

        boolean foundLowStock = false;
        for (Product product : products) {
            if (product.getStockQuantity() <= threshold) {
                System.out.println("  " + product.toString());
                foundLowStock = true;
            }
        }

        if (!foundLowStock) {
            System.out.println("  All products have sufficient stock!");
        }
        System.out.println("─────────────────────────────────────────────────────────────────");
    }
}
