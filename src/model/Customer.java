package model;

import java.util.List;

public class Customer {
    private String name;
    private List<Order> listOrder;

    public Customer(String name, List<Order> listOrder) {
        this.name = name;
        this.listOrder = listOrder;
    }

    public String getName() {
        return name;
    }

    public List<Order> getListOrder() {
        return listOrder;
    }

    public double total() {
        double sum = 0;
        for (Order o : listOrder) {
            sum += o.getTotal();
        }
        return sum;
    }
    
    
}//end class 
