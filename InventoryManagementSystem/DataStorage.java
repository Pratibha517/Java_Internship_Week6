
package InventoryManagementSystem;

import java.util.ArrayList;
import java.io.IOException;

public interface DataStorage {

    void saveProducts(ArrayList<Product> products)
            throws IOException;

    ArrayList<Product> loadProducts()
            throws IOException;
}

