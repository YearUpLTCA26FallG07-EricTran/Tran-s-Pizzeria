package com.pluralsight.models.Products;

import com.pluralsight.enums.Pizza.PizzaCrust;
import com.pluralsight.enums.Pizza.PizzaSize;
import com.pluralsight.models.Products.Toppings.Toppings;

import java.util.ArrayList;

public class Pizza extends Product {


    private PizzaSize size;
    private PizzaCrust crust;
    private ArrayList<Toppings> toppings = new ArrayList<>();

    public Pizza(PizzaSize size, PizzaCrust crust) {
        this.size = size;
        this.crust = crust;
    }


    public void addTopping(Toppings topping) {
        toppings.add(topping);
    }
    private boolean stuffedCrust;

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }



    @Override
    public double getPrice() {
        double price = size.getPrice();
        for (Toppings topping : toppings) {
            price += topping.getPrice(size);
        }
        return price;
    }

    @Override
    public String getDescription() {
        String description = size + " " + crust + " pizza with " + toppings;
        if (stuffedCrust) {
            description += " (stuffed crust)";
        }
        return description;
    }
}
