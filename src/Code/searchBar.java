/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class searchBar {
    // Specify the path to the text file containing the item details
    private static final String FILE_PATH = "E:\\JAVA\\JavaApplication2\\txt\\newEmployee.txt";

    // Method to search items by keyword and populate the table model with results
    public void search(String word, DefaultTableModel tableModel) {
        File input = new File(FILE_PATH);
        FileReader fr = null;
        String str;

        // Clear any existing rows in the table model before starting the search
        tableModel.setRowCount(0);

        try {
            fr = new FileReader(input);
            BufferedReader br = new BufferedReader(fr);

            while ((str = br.readLine()) != null) {
                if (str.contains(word)) {
                    // Parse item details from the line
                    String[] details = parseItemDetails(str);
                    
                    // If the details array has valid item data, add it to the table
                    if (details != null) {
                        tableModel.addRow(details);
                    }
                }
            }

            // If no items were found, show a message
            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No items found for the specified search term.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage());
        } finally {
            try {
                if (fr != null) fr.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    // Helper method to parse a line of item details
    private String[] parseItemDetails(String line) {
        try {
            // Assuming the line has data in format: "Item ID: 001, Name: Toy, Price: 10.00, Category: Pet Toys"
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

