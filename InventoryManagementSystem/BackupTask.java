
package InventoryManagementSystem;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BackupTask implements Runnable {

    @Override
    public void run() {

        try {
            File source = new File("inventory.txt");

            if (!source.exists()) {
                System.out.println("No inventory file found!");
                return;
            }

            String time = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            File backup = new File(
                "inventory_backup_" + time + ".txt"
            );

            Files.copy(
                source.toPath(),
                backup.toPath(),
                StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println(
                "Inventory backup completed successfully!"
            );

        } catch (IOException e) {
            System.out.println(
                "Backup failed: " + e.getMessage()
            );
        }
    }
}
