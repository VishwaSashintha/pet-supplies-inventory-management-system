package Code;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PetSupplySearcher {
    private static final String FILE_PATH = "C:\\Users\\Pasan\\Documents\\NetBeansProjects\\JavaApplication1\\txt\\addNewPetSupplies.txt";

    // Method to search items by category
    public List<String[]> searchByCategory(String category) {
        List<String[]> matchingItems = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = parseItemDetails(line);
                if (details != null && details[3].equalsIgnoreCase(category)) {
                    matchingItems.add(details);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage());
        }

        return matchingItems;
    }

    // Helper method to parse a line of item details
    private String[] parseItemDetails(String line) {
        try {
            String[] parts = line.split(", ");
            String itemId = parts[0].split(": ")[1];
            String itemName = parts[1].split(": ")[1];
            String price = parts[2].split(": ")[1];
            String category = parts[3].split(": ")[1];
            return new String[]{itemId, itemName, price, category};
        } catch (Exception e) {
            System.out.println("Error parsing line: " + line);
            return null;
        }
    }
}
