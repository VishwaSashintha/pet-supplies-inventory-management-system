/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PetSupplyViewer extends JFrame {
    private static final String FILE_PATH = "C:\\Users\\Pasan\\Documents\\NetBeansProjects\\JavaApplication1\\txt\\addNewPetSupplies.txt";
    private JTable table;

    public PetSupplyViewer() {
        setTitle("View Pet Supplies");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Table setup
        String[] columns = {"Item ID", "Item Name", "Quantity", "Price"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        
        // Load data from file and add to table model
        List<String[]> data = loadItemsFromFile();
        for (String[] row : data) {
            tableModel.addRow(row);
        }

        // Add table to scroll pane and set layout
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    // Method to load items from file
    private List<String[]> loadItemsFromFile() {
        List<String[]> items = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = parseItemDetails(line);
                if (details != null) {
                    items.add(details);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading items: " + e.getMessage());
        }

        return items;
    }

    // Method to parse a line of item details
    private String[] parseItemDetails(String line) {
        try {
            String[] parts = line.split(", ");
            String itemId = parts[0].split(": ")[1];
            String itemName = parts[1].split(": ")[1];
            String quantity = parts[2].split(": ")[1];
            String price = parts[3].split(": ")[1];
            return new String[]{itemId, itemName, quantity, price};
        } catch (Exception e) {
            System.out.println("Error parsing line: " + line);
            return null;
        }
    }
}

