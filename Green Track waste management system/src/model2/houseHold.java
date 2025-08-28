package model2;

import java.util.ArrayList;

public class houseHold {
    
        private int houseID;
        private String pAddress;
        private String headName;
        private String contactNumber;

        private ArrayList<wasteitems> wasteItems;

        public houseHold(int houseID, String pAddress, String headName, String contactNumber) {
            this.houseID = houseID;
            this.pAddress = pAddress;
            this.headName = headName;
            this.contactNumber = contactNumber;
            this.wasteItems = new ArrayList<>();
        }
 // These are the getter methods for the attributes
 public void addWasteItem(wasteitems item) {
            wasteItems.add(item);
            //System.out.println("Add new waste item: " + item);
            //System.out.println("Total Eco-Score for Household ID " + houseID + ": " + getTotalEcoScore()); 
        }
        public int getTotalEcoScore() {
            return wasteItems.stream().mapToInt(wasteitems::getEcoScore).sum();
        }
        
        public int getHouseID() {
            return houseID;
        }

        public String getpAddress() {
            return pAddress;
        }

        public String getHeadName() {
            return headName;
        }

        public String getContactNumber() {
            return contactNumber;
        }
        public ArrayList<wasteitems> getWasteItems() {
            return wasteItems;
        }
  
        // These are the setter methods for the attributes
       /* public void setHouseID(int houseID) {
            this.houseID = houseID;
        }
        public void setpAddress(String pAddress) {
            this.pAddress = pAddress;
        }
        public void setHeadName(String headName) {
            this.headName = headName;
        }
        public void setContactNumber(String contactNumber) {
            this.contactNumber = contactNumber;
        }*/

        // This is the toString method to display household information
        @Override
        public String toString() {
            return "Household ID: " + houseID + ", Address: " + pAddress + ", Head Name: " + headName + ", Contact Number: " + contactNumber + ", Total Eco-Score: " + getTotalEcoScore();
        }
}
