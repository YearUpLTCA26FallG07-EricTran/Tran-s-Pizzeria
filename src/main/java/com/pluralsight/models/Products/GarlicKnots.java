package com.pluralsight.models.Products;

public class GarlicKnots extends Product{
    private int quantity;

    public GarlicKnots(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public double getPrice() {
        return quantity * 1.50; // placeholder price per knot
    }

    @Override
    public String getDescription() {
        return quantity + " garlic knots";
    }
}
