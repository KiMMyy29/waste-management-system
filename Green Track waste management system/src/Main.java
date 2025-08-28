import java.util.List;
import java.util.Scanner;

import exception.InvalidWasteException;
import model2.collector;
import model2.houseHold;
import model2.wasteCategory;
//import model2.collector;
import model2.wasteitems;
import service.HouseholdService;
import service.WasteService;
import service.CollectorService;
import util.InputValidator;
import service.ReportService;

 
public class Main{
    static Scanner scanner = new Scanner(System.in);

    static final HouseholdService houseHoldService = new HouseholdService();
    static final CollectorService collectorService = new CollectorService();
    static final WasteService wasteService = new WasteService();
 public List<houseHold> gethouseHolds() {return gethouseHolds();}
 public List<collector> getCollectors() { return getCollectors(); }
 public List<wasteitems> getWasteItems() { return getWasteItems(); }
    //static int householdIDCounter = 1;
    //static int collectorIDCounter = 1;

    public static void main(String[] args) throws InvalidWasteException {
        int choice = -1;
        do {
            System.out.println("\n*******Welcome To Green Track's Waste Management System*******");
            System.out.println("\n1. Register Household information: ");
            System.out.println("2. Register waste collector: ");
            System.out.println("3. Submit waste items: ");
            System.out.println("4. View all waste submmissions: ");
            System.out.println("5. Calculate Eco-Impact");
            System.out.println("6. View system report");
            System.out.println("7. Exit");
            System.out.print("\nEnter your choice: ");
            

            String input = scanner.nextLine().trim();
            Integer parsed = InputValidator.parseInt(input);
            choice = (parsed == null) ? -1 : parsed;

            switch (choice) {
                case 1:
                    registerHousehold();
                    break;
                case 2:
                    registerCollector();
                    break;
                case 3:
                    submitWaste();
                    
                    break;
                case 4:
                    viewWasteSubmmissios();
                    break;
                case 5:
                    calculateEcoImpact();
                    break;
                case 6:
                    ReportService.generateReport(houseHoldService.getHouseHolds(), 
                    collectorService.getCollectors(), 
                    wasteService.getAll());

                    break;
                case 7:
                    System.out.println("KIMBERLY THANKS YOU FOR USING THE SYSTEM, BYEEE!!!!!!!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);
    }

//menu methods
// Method to register a new household
    static void registerHousehold() throws InvalidWasteException {
        System.out.println("-------Register New HouseHold------");
        System.out.print("\nEnter Address: ");
        String pAddress = scanner.nextLine();
        System.out.print("Enter Head of Household Name: ");
        String headName = scanner.nextLine();
        System.out.print("Enter Contact Number: ");
        String contactNumber = scanner.nextLine();

        houseHold h = houseHoldService.register(pAddress, headName, contactNumber);
        System.out.println("Household registered successfully with ID: " + h.getHouseID());
    }
// Method to register a new waste collector
    static void registerCollector() {
        System.out.println("--------Register New Collector-------");
        System.out.print("\nEnter Collector Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Service Area: ");
        String serviceArea = scanner.nextLine();

    var c = collectorService.register(name, serviceArea);
        System.out.println("Collector registered successfully with ID: " + c.getID());
    }

    // Method to submit waste items for a household
    static void submitWaste() throws InvalidWasteException {
        System.out.println("------Register waste items------");
        System.out.print("Enter Household ID: ");
        Integer id = InputValidator.parseInt(scanner.nextLine());
        houseHold h = (id == null) ? null : houseHoldService.findById(id);

        if (h == null) {
            System.out.println("Household not found. Please register first.");
            return;
        }

        System.out.print("Enter item name : ");
        String itemName = scanner.nextLine();

        System.out.println("Enter Waste Type (e.g., Plastic, Paper, Glass, Metal, Organic, Recyclable, Hazardous, Other): ");
String typeInput = scanner.nextLine().trim();

wasteCategory category = null;
try {
    category = wasteCategory.valueOf(typeInput.substring(0,1).toUpperCase() + typeInput.substring(1).toLowerCase() ); 
} catch (IllegalArgumentException e) {
    System.out.println("Invalid waste type entered! Defaulting to OTHER.");
    category = wasteCategory.Other;
}
        

        System.out.println("Enter Weight : ");
        Double weight = InputValidator.parsePositiveDouble(scanner.nextLine());
        if (weight == null)
        {
            System.out.println("Invalid weight. Please Enter valid number (e.g. 34.6)");
            return;
        }
   wasteitems item = wasteService.submit(h, itemName, category, weight, typeInput);
    System.out.println("Submitted: " + item);
    System.out.println("\nHousehold " + h.getHouseID() + "\nTotal eco-score: " + h.getTotalEcoScore() + "GSP");

       
    }


    //view waste submissions
        static void viewWasteSubmmissios() {
           var list = wasteService.getAll();
           if (list.isEmpty()) {
            System.out.println("No waste Submissions Found!");
            return;
            
           }System.out.println("\n------Waste Submissions-------");
        for (wasteitems wi : list) {
            System.out.println(wi);
        }
          
        }

    // Method to calculate eco-impact based on waste submissions
     static void calculateEcoImpact ()
           {
            System.out.println("Total Eco-Impact: " + wasteService.totalEcoImpact() + "GSP");
           }

    // view system report
    static void viewSystemReport() {
        System.out.println("---------System Report----------");
        System.out.println("System Report:");
        System.out.println("Total Households: " + houseHoldService.getAll().size());
        System.out.println("Total Collectors: " + collectorService.getAll().size());
        System.out.println("Total Waste Submissions: " + wasteService.getAll().size());
        calculateEcoImpact();
    }
    
   
}

