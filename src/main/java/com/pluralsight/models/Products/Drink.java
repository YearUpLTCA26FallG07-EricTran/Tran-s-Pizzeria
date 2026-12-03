package com.pluralsight.models.Products;


import com.pluralsight.enums.DrinkSize;

public class Drink extends Product {
    private DrinkSize size;
    private String flavor;

    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public double getPrice() {
        return size.getPrice();
    }

    @Override
    public String getDescription() {
        return size + " " + flavor;
    }
}
