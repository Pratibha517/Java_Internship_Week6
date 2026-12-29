
package InventoryManagementSystem;

import java.util.ArrayList;
import java.io.IOException;

public class InventoryManager {

    private ArrayList<Product> products = new ArrayList<>();

    private DataStorage storage =
            new FileDataStorage("inventory.txt");

    // Constructor: Load saved products
    public InventoryManager() {

        try {
            products = storage.loadProducts();
            System.out.println("Inventory data loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading inventory data: "
                    + e.getMessage());
        }
    }

    // Save data
    private void saveData() {

        try {
            storage.saveProducts(products);

        } catch (IOException e) {
            System.out.println("Error saving data: "
                    + e.getMessage());
        }
    }

    // Add product
    public void addProduct(Product product) {

        for (Product p : products) {

            if (p.getProductId() == product.getProductId()) {
                System.out.println("Error: Product ID already exists!");
                return;
            }
        }

        products.add(product);
        saveData();

        System.out.println("Product added successfully!");
    }

    // View products
    public void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Product p : products) {
            System.out.println("----------------------");
            p.displayProduct();
        }
    }

    // Search product
    public void searchProduct(int id) {

        for (Product p : products) {

            if (p.getProductId() == id) {
                System.out.println("Product Found!");
                p.displayProduct();
                return;
            }
        }

        System.out.println("Product not found!");
    }

    // Update product
    public void updateProduct(int id, double newPrice,
                              int newQuantity) {

        for (Product p : products) {

            if (p.getProductId() == id) {

                p.setPrice(newPrice);
                p.setQuantity(newQuantity);

                saveData();

                System.out.println("Product updated successfully!");
                return;
            }
        }

        System.out.println("Product not found!");
    }

    // Delete product
    public void deleteProduct(int id) {

        for (Product p : products) {

            if (p.getProductId() == id) {

                products.remove(p);
                saveData();

                System.out.println("Product deleted successfully!");
                return;
            }
        }

        System.out.println("Product not found!");
    }
}
