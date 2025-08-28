package service;
import model2.wasteitems;
import model2.houseHold;
import model2.wasteCategory;
import exception.InvalidWasteException;
import java.util.List;


import java.util.ArrayList;

public class WasteService {
    private final List<wasteitems> allWaste = new ArrayList<>();
    private static List<wasteitems> wasteItems = new ArrayList<>();
    
    public void addWasteItem (wasteitems item) {
        wasteItems.add(item);
    }
   
    public void addWasteItem(String itemName, String type, String  Type, double weight, wasteCategory category) {
        try {
            wasteitems item = new wasteitems(itemName, weight, category, type, Type);
            wasteItems.add(item);
            System.out.println("Waste item added successfully!");
        } catch (InvalidWasteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public wasteitems submit(houseHold houseHold, String itemName, wasteCategory category, double weight, String type) throws InvalidWasteException {
       wasteitems item = new wasteitems (itemName, weight, category, type, type);
         allWaste.add(item);

         if (houseHold != null) {
             houseHold.addWasteItem(item);
         }
            return item;
    }

    public List<wasteitems> getAll() {
        return allWaste;
    }

    public int totalEcoImpact(){
        return allWaste.stream().mapToInt(wasteitems::getEcoScore).sum();
    }

     public static List<wasteitems> getWasteItems() {
        return wasteItems;
    }
    
}
