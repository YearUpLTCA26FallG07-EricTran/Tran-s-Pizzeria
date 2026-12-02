package com.pluralsight.models.Products.Toppings;

import com.pluralsight.enums.Pizza.PizzaSize;
import com.pluralsight.enums.Pizza.Toppings.MeatType;

public class Meat extends Toppings {
    private boolean extra;

    public Meat(MeatType type, boolean extra) {
        super(type.toString());
        this.extra = extra;
    }

    @Override
    public double getPrice(PizzaSize size) {
        return switch (size) {
            case PERSONAL -> extra ? 0.50 : 1.00;
            case MEDIUM -> extra ? 1.00 : 2.00;
            case LARGE -> extra ? 1.50 : 3.00;
        };
    }
}