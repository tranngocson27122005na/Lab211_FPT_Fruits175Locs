package model;

public class Order {
    private int quantity;
    private Fruit fruit;

    public Order(int quantity, Fruit fruit) {
        this.quantity = quantity;
        this.fruit = fruit;
    }

    public int getQuantity() {
        return quantity;
    }

    public Fruit getFruit() {
        return fruit;
    }

    public double getPrice() {
        return fruit.getPrice();
    }

    public double getTotal() {
        return quantity * fruit.getPrice();
    }
    
    
}
