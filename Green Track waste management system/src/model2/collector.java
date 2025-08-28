package model2;

//import java.util.ArrayList;

public class collector {
    //private ArrayList<wasteCategory>items;
    private int ID;
    private String name;
    private String serviceArea;

    public collector(int ID, String name, String serviceArea) {
        this.ID = ID;
        this.name = name;
        this.serviceArea = serviceArea;
    }
    // Getter methods for the attributes
    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getServiceArea() {
        return serviceArea;
    }

    // Setter methods for the attributes
    /*public void setID(int ID) {
        this.ID = ID;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setServiceArea(String serviceArea) {
        this.serviceArea = serviceArea;
    }*/


    // toString method to display collector information
    @Override
    public String toString() {
        return "Collector ID: " + ID + ", Name: " + name + ", Service Area: " + serviceArea;
    }
}
