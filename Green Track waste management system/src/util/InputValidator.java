package util;

public class InputValidator extends Exception {
    public static Integer parseInt (String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return null;
        }
    }

    public static Double parsePositiveDouble (String s) {
        if (s == null) return null;
        try {
            double k=Double.parseDouble(s.trim().replaceAll("[^0-9.]", ""));
            return k>0?k:null;
        } catch (Exception e) {
            return null;
        
    }

    
    
    }
     public static double kilogramsToTons(double kilograms) {

        return kilograms / 1000.0;
    }
}
