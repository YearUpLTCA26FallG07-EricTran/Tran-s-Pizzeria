package com.pluralsight.enums.Pizza;

public enum PizzaSize {
    PERSONAL(8.50),
    MEDIUM(12.00),
    LARGE(16.00);

    private final double price;

    PizzaSize(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
