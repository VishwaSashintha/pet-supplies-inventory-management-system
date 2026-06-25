/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class PetSupplyItem {
    private String itemId;
    private String itemName;
    private String category;
    private String price;
    private static final String FILE_PATH = "C:\\Users\\Pasan\\Documents\\NetBeansProjects\\JavaApplication1\\txt\\addNewPetSupplies.txt";

    // Constructor
    public PetSupplyItem(String itemId, String itemName, String category, String price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
    }

    // Method to save item to a file
    public boolean saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write("Item ID: " + itemId + ", ");
            writer.write("Item Name: " + itemName + ", ");
            writer.write("Category: " + category + ", ");
            writer.write("Price: " + price);
            writer.newLine();
            return true;  // Success
        } catch (IOException e) {
            System.out.println("Error saving item: " + e.getMessage());
            return false;  // Failure
        }
    }
    
    
}