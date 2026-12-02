package com.pluralsight.models.Products;

import com.pluralsight.enums.Pizza.PizzaCrust;
import com.pluralsight.enums.Pizza.PizzaSize;

import java.util.ArrayList;

public class Pizza extends Product {


    private PizzaSize size;
    private PizzaCrust crust;
    private ArrayList<String> toppings = new ArrayList<>();

    public Pizza(PizzaSize size, PizzaCrust crust) {
        this.size = size;
        this.crust = crust;
    }

    public void addTopping(String topping) {
        toppings.add(topping);
    }

    @Override
    public double getPrice() {
        double price = 8.50; // placeholder base price
        price += toppings.size() * 1.00; // placeholder per topping
        return price;
    }

    @Override
    public String getDescription() {
        return size + " " + crust + " pizza with " + toppings;
    }
}
