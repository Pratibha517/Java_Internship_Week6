
package InventoryManagementSystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();

        int choice = 0;

        do {
            try {
                System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Product");
                System.out.println("2. View All Products");
                System.out.println("3. Search Product");
                System.out.println("4. Update Product");
                System.out.println("5. Delete Product");
                System.out.println("6. Backup Inventory");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1: {
                        System.out.println("\n1. Normal Product");
                        System.out.println("2. Electronics Product");

                        System.out.print("Select Product Type: ");
                        int type = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Product ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter Quantity: ");
                        int quantity = Integer.parseInt(sc.nextLine());

                        if (id <= 0 || price < 0 || quantity < 0
                                || name.trim().isEmpty()
                                || category.trim().isEmpty()) {

                            System.out.println("Invalid product details!");
                            break;
                        }

                        Product p;

                        if (type == 1) {

                            p = new Product(
                                id, name, category, price, quantity
                            );

                        } else if (type == 2) {

                            System.out.print("Enter Warranty (months): ");
                            int warranty = Integer.parseInt(sc.nextLine());

                            if (warranty < 0) {
                                System.out.println("Invalid warranty!");
                                break;
                            }

                            p = new ElectronicsProduct(
                                id, name, category, price,
                                quantity, warranty
                            );

                        } else {
                            System.out.println("Invalid product type!");
                            break;
                        }

                        manager.addProduct(p);
                        break;
                    }

                    case 2: {
                        manager.viewProducts();
                        break;
                    }

                    case 3: {
                        System.out.print("Enter Product ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        manager.searchProduct(id);
                        break;
                    }

                    case 4: {
                        System.out.print("Enter Product ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter New Quantity: ");
                        int quantity = Integer.parseInt(sc.nextLine());

                        if (price < 0 || quantity < 0) {
                            System.out.println("Invalid price or quantity!");
                            break;
                        }

                        manager.updateProduct(id, price, quantity);
                        break;
                    }

                    case 5: {
                        System.out.print("Enter Product ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        manager.deleteProduct(id);
                        break;
                    }

                    case 6: {
                        Thread backupThread = new Thread(new BackupTask());

                        backupThread.start();

                         break;
                            }

                    case 7: {
                        System.out.println(
                         "Thank you for using Inventory Management System!"
                        );
                         break;
                        }

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");

            } catch (Exception e) {
                System.out.println("Something went wrong: "
                        + e.getMessage());
            }

        }  while (choice != 7);

        sc.close();
    }
}

