package controller;

import model.Customer;
import model.Fruit;
import model.Order;
import util.CheckValidation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShoppingManager {
    private List<Customer> listCus = new ArrayList<>();
    private List<Fruit> listFruit = new ArrayList<>();
    private Scanner sc;

    public ShoppingManager(Scanner sc) {
        this.sc = sc;
    }

    public Fruit getFruitById(int id) {
        for (Fruit f : listFruit) {
            if (f.getId() == id) return f;
        }
        return null;
    }

    public void addFruit(Fruit fruit) {
        if (getFruitById(fruit.getId()) != null) {
            System.out.println("❌ Fruit already exists");
            return;
        }
        listFruit.add(fruit);
        System.out.println("✅ Fruit added");
    }

    public void printListFruit() {
        System.out.println("| ID | Name | Origin | Price | Quantity |");
        for (Fruit f : listFruit) {
            System.out.printf("| %d | %s | %s | %.2f | %d |\n",
                    f.getId(), f.getName(), f.getOrigin(), f.getPrice(), f.getQuantity());
        }
    }

    public void shopping() {
        if (listFruit.isEmpty()) {
            System.out.println("❌ No fruit available");
            return;
        }

        List<Order> listOrder = new ArrayList<>();

        do {
            printListFruit();
            int id = CheckValidation.inputPositiveInt(sc, "Choose fruit ID: ");
            Fruit f = getFruitById(id);

            if (f == null) {
                System.out.println("❌ Fruit not found");
                continue;
            }

            int quantity = CheckValidation.inputPositiveInt(sc, "Enter quantity: ");
            if (quantity > f.getQuantity()) {
                System.out.println("❌ Not enough stock");
                continue;
            }

            listOrder.add(new Order(quantity, f));
            f.setQuantity(f.getQuantity() - quantity);

        } while (CheckValidation.confirmYesNo(sc, "Continue shopping (Y/N): "));

        String name = CheckValidation.inputNonEmptyString(sc, "Enter customer name: ");
        listCus.add(new Customer(name, listOrder));
        System.out.println("✅ Order completed");
    }

    public void viewOrder() {
        if (listCus.isEmpty()) {
            System.out.println("❌ No orders");
            return;
        }

        for (Customer c : listCus) {
            System.out.println("Customer: " + c.getName());
            System.out.println("Product | Quantity | Price | Total");
            for (Order o : c.getListOrder()) {
                System.out.printf("%s | %d | %.2f | %.2f\n",
                        o.getFruit().getName(),
                        o.getQuantity(),
                        o.getPrice(),
                        o.getTotal());
            }
            System.out.println("TOTAL: " + c.total());
        }
    }
    
    
}//end class 
