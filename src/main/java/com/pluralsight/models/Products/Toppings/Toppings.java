package com.pluralsight.models.Products.Toppings;

import com.pluralsight.enums.Pizza.PizzaSize;

public class Toppings {
    private String name;

    public Toppings(String name) {
        this.name = name;
    }

    // regular toppings and sauces are included, so they cost 0
    public double getPrice(PizzaSize size) {
        return 0.0;
    }

    @Override
    public String toString() {
        return name;
    }
}