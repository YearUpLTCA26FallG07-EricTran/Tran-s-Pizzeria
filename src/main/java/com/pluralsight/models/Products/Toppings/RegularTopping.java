package com.pluralsight.models.Products.Toppings;

import com.pluralsight.enums.Pizza.Toppings.RegularToppingType;

public class RegularTopping extends Toppings {

    public RegularTopping(RegularToppingType type) {
        super(type.toString());
    }
}