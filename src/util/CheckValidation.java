package util;

import java.util.Scanner;

public class CheckValidation {

    public static int inputPositiveInt(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int n = Integer.parseInt(sc.nextLine());
                if (n > 0) return n;
                System.out.println("❌ Must be > 0");
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid integer");
            }
        }
    }

    public static double inputPositiveDouble(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double n = Double.parseDouble(sc.nextLine());
                if (n > 0) return n;
                System.out.println("❌ Must be > 0");
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid number");
            }
        }
    }

    public static String inputNonEmptyString(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("❌ Cannot be empty");
        }
    }

    public static boolean confirmYesNo(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine();
            if (s.equalsIgnoreCase("y")) return true;
            if (s.equalsIgnoreCase("n")) return false;
            System.out.println("❌ Enter Y or N");
        }
    }
    
}//end class 
