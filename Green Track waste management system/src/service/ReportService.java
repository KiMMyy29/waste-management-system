package service;

import model2.houseHold;
import model2.collector;
import model2.wasteitems;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportService {

     public static void generateReport(List<houseHold> houseHolds, List<collector> collectors, List<wasteitems> wasteItemsList){
        System.out.println("-----System Report--------");
        System.out.println("Total Registered House holds: " + houseHolds.size());
        System.out.println("\nTotal Registered Collectors: " + collectors.size());
        Map<String, Double> weightByType = new HashMap<>();
        Map<String, Double> impactByType = new HashMap<>();

        for (wasteitems item : wasteItemsList) {
             String Type = item.getType();
             double weight = item.getWeight();
             double multiplier = item.getGspMultiplier();

        weightByType.put(Type, weightByType.getOrDefault(Type, 0.0)+ weight);

        double impact = weight * multiplier ;
        impactByType.put(Type, impactByType.getOrDefault(Type, 0.0) + impact);

        }

        System.out.println("\nTotal Waste Submitted by Category: ");

        for (String type : weightByType.keySet()) {
           System.out.println(" " + type + ":" + weightByType.get(type) + " kg");

        }
        System.out.println("\nEco-Impact Score by Category: ");
        for (String type : impactByType.keySet()) {
            System.out.println(" " + type + ": " + impactByType.get(type) + " GSP");

        }


      }
      
}
