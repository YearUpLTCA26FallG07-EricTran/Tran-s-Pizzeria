package com.pluralsight;

import com.pluralsight.UI.UserInterface;
import com.pluralsight.enums.DrinkSize;
import com.pluralsight.enums.Pizza.PizzaCrust;
import com.pluralsight.enums.Pizza.PizzaSize;
import com.pluralsight.enums.Pizza.Toppings.CheeseType;
import com.pluralsight.enums.Pizza.Toppings.MeatType;
import com.pluralsight.enums.Pizza.Toppings.RegularToppingType;
import com.pluralsight.enums.Pizza.Toppings.Sauces;
import com.pluralsight.models.Order;
import com.pluralsight.models.Products.Drink;
import com.pluralsight.models.Products.Pizza;
import com.pluralsight.models.Products.Toppings.Cheese;
import com.pluralsight.models.Products.Toppings.Meat;
import com.pluralsight.models.Products.Toppings.RegularTopping;
import com.pluralsight.models.Products.Toppings.Sauce;
import com.pluralsight.util.ReceiptWriter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        UserInterface.displayHomeScreen();

    }
}
