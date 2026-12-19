import java.util.Scanner;

public class Main {
    private static Inventory inventory = new Inventory();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println();
        System.out.println("║          PRODUCT INVENTORY MANAGEMENT SYSTEM                  ║");
        System.out.println();

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    listProducts();
                    break;
                case 3:
                    increaseStock();
                    break;
                case 4:
                    decreaseStock();
                    break;
                case 5:
                    running = false;
                    System.out.println("\n👋 Thank you for using the Inventory System!");
                    System.out.println("   Goodbye!\n");
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please select 1-5.\n");
            }
        }

        scanner.close();
    }

    // Display menu
    private static void displayMenu() {
        System.out.println("\n═══════════════════ MAIN MENU ═══════════════════");
        System.out.println("  1) Add product");
        System.out.println("  2) List products");
        System.out.println("  3) Increase stock");
        System.out.println("  4) Decrease stock");
        System.out.println("  5) Exit");
        System.out.println("═════════════════════════════════════════════════");
    }

    // Add a new product
    private static void addProduct() {
        System.out.println("\n--- ADD NEW PRODUCT ---");

        int id = getIntInput("Enter Product ID: ");

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        double price = getDoubleInput("Enter Product Price (₹): ");

        int stock = getIntInput("Enter Initial Stock Quantity: ");

        if (stock < 0) {
            System.out.println("✗ Error: Stock cannot be negative!");
            return;
        }

        Product product = new Product(id, name, price, stock);
        inventory.addProduct(product);
    }

    // List all products
    private static void listProducts() {
        inventory.listProducts();
    }

    // Increase stock of a product
    private static void increaseStock() {
        System.out.println("\n--- INCREASE STOCK ---");

        int id = getIntInput("Enter Product ID: ");

        Product product = inventory.findById(id);

        if (product == null) {
            System.out.println("✗ Error: Product with ID " + id + " not found!");
            return;
        }

        System.out.println("Selected: " + product.getName() + " (Current stock: " + product.getStockQuantity() + ")");

        int amount = getIntInput("Enter amount to increase: ");

        product.increaseStock(amount);
    }

    // Decrease stock of a product
    private static void decreaseStock() {
        System.out.println("\n--- DECREASE STOCK ---");

        int id = getIntInput("Enter Product ID: ");

        Product product = inventory.findById(id);

        if (product == null) {
            System.out.println("✗ Error: Product with ID " + id + " not found!");
            return;
        }

        System.out.println("Selected: " + product.getName() + " (Current stock: " + product.getStockQuantity() + ")");

        int amount = getIntInput("Enter amount to decrease: ");

        product.decreaseStock(amount);
    }

    // Helper method to get integer input with validation
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
            }
        }
    }

    // Helper method to get double input with validation
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
            }
        }
    }
}