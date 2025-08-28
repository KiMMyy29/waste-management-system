package model2;


public enum wasteCategory {
    Plastic(2.0, "Causes long-term environmental damage!"),
    Paper(1.0, "Easily recyclable and biodegradable!"), 
    Glass(1.5, "Can be recycled indefinitely without loss of quality!"),
    Metal(2.5, "High energy consumption in production but recyclable!"),
    Organic(0.5, "Biodegradable and compostable!"),
    Recyclable(1.0, "Can be processed and reused!"),
    Hazardous(3.0, "Requires special handling and disposal!"),
    Other(1.0, "General waste with moderate impact!");

    private final double multiplier;
    private final String instructions;

    wasteCategory(double multiplier, String instructions) {
        this.multiplier = multiplier;
        this.instructions = instructions;
    }

    public double getMultiplier() {
        return multiplier;
    }

    public String getInstructions() {
        return instructions;
    }

    double getWeight() {
        return 0;
    }

    public String toString() {
        return this.name() + " (Multiplier: " + multiplier + ", Instructions: " + instructions + ")";
    }

    

}