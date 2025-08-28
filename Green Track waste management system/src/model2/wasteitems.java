package model2;

import exception.InvalidWasteException;

public class wasteitems{
    
private String itemName;
private String type;
private String Type;
private double weight;
private int ecoScore;

private wasteCategory category;
//private double GspMultiplier;
public wasteitems(String itemName, double weight, wasteCategory category, String type, String Type ) throws InvalidWasteException{

this.itemName = itemName;
this.category= category;
this.weight = weight;

    this.category = mapType(type);
    this.ecoScore = calculateEcoScore();
    this.type = type;
this.Type = Type;


}


private wasteCategory mapType(String type) {
    if (type == null) return wasteCategory.Other;
    String t = type.trim().toLowerCase();
    if (t.contains("plastic")) {
        return wasteCategory.Plastic;
    } else if (t.contains("paper") || t.contains("cardboard")) {
        return wasteCategory.Paper;
    } else if (t.contains("glass")) {
        return wasteCategory.Glass;
    } else if (t.contains("metal")) {
        return wasteCategory.Metal;
    } else if (t.contains("organic") || t.contains("food") || t.contains("biodegradable") || t.contains("compost")) {
        return wasteCategory.Organic;
    } else if (t.contains("recyclable")) {
        return wasteCategory.Recyclable;
    } else if (t.contains("hazardous") || t.contains("chemicals") || t.contains("paint") || t.contains("battery")) {
        return wasteCategory.Hazardous;
    } else {
        return wasteCategory.Other;
    }
}

// Getter methods for the attributes
public int getEcoScore() {
    return ecoScore;
}
public wasteCategory getCategory() {
    return category;
}

public String getItemName() {
    return itemName;    
}
public String getType() {
    return Type;
}
public double getWeight() {
    return weight;
}
public double getGspMultiplier() {
    return category.getMultiplier();
            
}

 
public String type ()
{
     return type;
}

public double calculateEcoImpact(){
    return weight *getGspMultiplier();
}

public int calculateEcoScore() {
    return (int) Math.round(weight * category.getMultiplier()); 
}



@Override
public String toString() {
    return "\nWaste Item Name: " + itemName + ",\n Weight: " + weight + "kg,\n Eco-Score: " + ecoScore + "GSP,\n Category: " + category.name() + ",\n Instructions: " + category.getInstructions();
}


}
