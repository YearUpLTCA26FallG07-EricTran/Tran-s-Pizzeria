package com.pluralsight.models.Products.Toppings;

import com.pluralsight.enums.Pizza.PizzaSize;
import com.pluralsight.enums.Pizza.Toppings.CheeseType;

public class Cheese extends Toppings {
    private boolean extra;

    public Cheese(CheeseType type, boolean extra) {
        super(type.toString());
        this.extra = extra;
    }

    @Override
    public double getPrice(PizzaSize size) {
        return switch (size) {
            case PERSONAL -> extra ? 0.30 : 0.75;
            case MEDIUM -> extra ? 0.60 : 1.50;
            case LARGE -> extra ? 0.90 : 2.25;
        };
    }
}