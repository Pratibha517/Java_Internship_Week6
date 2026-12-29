
package InventoryManagementSystem;

import java.util.ArrayList;
import java.io.*;

public class FileDataStorage implements DataStorage {

    private String fileName;

    public FileDataStorage(String fileName) {
        this.fileName = fileName;
    }

    // Save products into file
    @Override
    public void saveProducts(ArrayList<Product> products)
            throws IOException {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(fileName))) {

            for (Product p : products) {

                String data =
                    p.getProductId() + "|" +
                    p.getProductName() + "|" +
                    p.getCategory() + "|" +
                    p.getPrice() + "|" +
                    p.getQuantity();

                // Save warranty for electronics products
                if (p instanceof ElectronicsProduct) {

                    ElectronicsProduct ep =
                            (ElectronicsProduct) p;

                    data += "|" + ep.getWarrantyMonths();
                }

                writer.write(data);
                writer.newLine();
            }
        }
    }

    // Load products from file
    @Override
    public ArrayList<Product> loadProducts()
            throws IOException {

        ArrayList<Product> products = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {
            return products;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String category = data[2];
                    double price = Double.parseDouble(data[3]);
                    int quantity = Integer.parseInt(data[4]);

                    if (data.length == 5) {

                        // Load normal product
                        products.add(new Product(
                            id, name, category, price, quantity
                        ));

                    } else if (data.length == 6) {

                        // Load electronics product
                        int warranty =
                                Integer.parseInt(data[5]);

                        products.add(new ElectronicsProduct(
                            id, name, category, price,
                            quantity, warranty
                        ));

                    } else {
                        System.out.println(
                            "Skipping invalid product record."
                        );
                    }

                } catch (NumberFormatException |
                         ArrayIndexOutOfBoundsException e) {

                    System.out.println(
                        "Skipping invalid product record."
                    );
                }
            }
        }

        return products;
    }
}
