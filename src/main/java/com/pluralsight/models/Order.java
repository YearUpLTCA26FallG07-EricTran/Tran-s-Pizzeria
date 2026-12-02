package com.pluralsight.models;

import com.pluralsight.models.Products.Product;

import java.util.ArrayList;

public class Order {

    private ArrayList<Product> products = new ArrayList<>();



    public void addItem(Product product) {
        products.add(product);
    }

    public double getTotal() {
        double total = 0;

        for (Product product : products) {
            total += product.getPrice();
        }

        return total;
    }

    //Checks for what's in the order
    public ArrayList<Product> getProducts() {
        return products;
    }
    //Check if customer has ordered anything
    public boolean isEmpty() {
        return products.isEmpty();
    }
    //Allows to clear an order if cancelled
    public void clearOrder () {
        products.clear();
    }

}
