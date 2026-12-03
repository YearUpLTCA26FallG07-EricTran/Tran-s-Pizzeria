package com.pluralsight.models.Products.Toppings;

import com.pluralsight.enums.Pizza.Toppings.Sauces;

public class Sauce extends Toppings {

    public Sauce(Sauces type) {
        super(type.toString());
    }
}