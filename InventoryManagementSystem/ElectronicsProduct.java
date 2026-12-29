
package InventoryManagementSystem;

public class ElectronicsProduct extends Product {

    private int warrantyMonths;

    // Constructor
    public ElectronicsProduct(int productId, String productName,
            String category, double price, int quantity,
            int warrantyMonths) {

        super(productId, productName, category, price, quantity);

        this.warrantyMonths = warrantyMonths;
    }

    // Getter
    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    // Method Overriding (Polymorphism)
    @Override
    public void displayProduct() {

        super.displayProduct();

        System.out.println("Warranty: "
                + warrantyMonths + " months");
    }
}
