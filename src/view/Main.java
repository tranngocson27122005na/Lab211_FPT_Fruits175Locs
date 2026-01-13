package view;

import controller.ShoppingManager;
import model.Fruit;
import util.CheckValidation;

import java.util.Scanner;

public class Main {

    public static void printMenu() {
        System.out.println("\nFRUIT SHOP SYSTEM");
        System.out.println("1. Create Fruit");
        System.out.println("2. View Orders");
        System.out.println("3. Shopping");
        System.out.println("4. Exit");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingManager sm = new ShoppingManager(sc);
        int choice;

        do {
            printMenu();
            choice = CheckValidation.inputPositiveInt(sc, "Your choice: ");

            switch (choice) {
                case 1:
                    int id = CheckValidation.inputPositiveInt(sc, "ID: ");
                    String name = CheckValidation.inputNonEmptyString(sc, "Name: ");
                    double price = CheckValidation.inputPositiveDouble(sc, "Price: ");
                    int quantity = CheckValidation.inputPositiveInt(sc, "Quantity: ");
                    String origin = CheckValidation.inputNonEmptyString(sc, "Origin: ");
                    sm.addFruit(new Fruit(id, name, price, quantity, origin));
                    break;
                case 2:
                    sm.viewOrder();
                    break;
                case 3:
                    sm.shopping();
                    break;
                case 4:
                    System.out.println("👋 Goodbye");
                    break;
                default:
                    System.out.println("❌ Invalid choice");
            }
        } while (choice != 4);
    }
    
    
}//end class 
