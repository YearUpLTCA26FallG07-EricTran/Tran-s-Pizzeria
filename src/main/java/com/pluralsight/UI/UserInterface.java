package com.pluralsight.UI;

import com.pluralsight.enums.DrinkSize;
import com.pluralsight.enums.Pizza.PizzaCrust;
import com.pluralsight.enums.Pizza.PizzaSize;
import com.pluralsight.enums.Pizza.Toppings.CheeseType;
import com.pluralsight.enums.Pizza.Toppings.MeatType;
import com.pluralsight.enums.Pizza.Toppings.RegularToppingType;
import com.pluralsight.enums.Pizza.Toppings.Sauces;
import com.pluralsight.models.Order;
import com.pluralsight.models.Products.Drink;
import com.pluralsight.models.Products.GarlicKnots;
import com.pluralsight.models.Products.Pizza;
import com.pluralsight.models.Products.Toppings.Cheese;
import com.pluralsight.models.Products.Toppings.Meat;
import com.pluralsight.models.Products.Toppings.RegularTopping;
import com.pluralsight.models.Products.Toppings.Sauce;
import com.pluralsight.util.ReceiptWriter;

public class UserInterface {



    public static void displayHomeScreen() {



            String homeScreenText = """
                    
                      ================================
                                HOME SCREEN
                      ================================
                    
                    
                      1) New Order
                      0) Exit
                    
                    
                    Select an Option: """;
            int choice;
        do {
            choice = Console.promptForInt(homeScreenText);

            switch(choice) {
                case 1 -> starNewOrder();
                case 0 -> System.out.println("Closing POS system");
                default -> System.out.println("f");
            }
        } while (choice != 0);
    }

    private static void starNewOrder() {
        Order order = new Order();
        String menu = """
                ===START YOUR ORDER===
                1) Add Pizza
                2) Add Drink
                3) Add Garlic Knots
                4) Checkout
                0) Cancel Order
                Select an option: """;
        int choice;
        do {
            choice = Console.promptForInt(menu);
            switch (choice) {
                case 1 -> addPizza(order);
                case 2 -> addDrink(order);
                case 3 -> addGarlicKnots(order);
                case 4 -> {
                    if (checkout(order)) return;
                }
                case 0 -> order.clearOrder();
                default -> System.out.println("Invalid");
            }
        } while (choice != 0 );
    }

    private static <T> T chooseFromList(String title, T[] options) {
        while (true) {
            System.out.println(title);
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("0) None / Done");

            int choice = Console.promptForInt("Select an option: ");
            if (choice == 0) return null;
            if (choice >= 1 && choice <= options.length) return options[choice - 1];
            System.out.println("Invalid option.");
        }
    }

    private static void addPizza(Order order) {
        PizzaCrust crust = chooseFromList("Select your crust:", PizzaCrust.values());
        if (crust == null) return;

        PizzaSize size = chooseFromList("Pizza size:", PizzaSize.values());
        if (size == null) return;

        Pizza pizza = new Pizza(size, crust);

        MeatType meat;
        while ((meat = chooseFromList("Meat (0 when done):", MeatType.values())) != null) {
            pizza.addTopping(new Meat(meat, false));
            if (Console.promptForChar("Extra " + meat + "? (Y/N): ", "YN") == 'Y') {
                pizza.addTopping(new Meat(meat, true));
            }
        }

        CheeseType cheese;
        while ((cheese = chooseFromList("Cheese (0 when done):", CheeseType.values())) != null) {
            pizza.addTopping(new Cheese(cheese, false));
            if (Console.promptForChar("Extra " + cheese + "? (Y/N): ", "YN") == 'Y') {
                pizza.addTopping(new Cheese(cheese, true));
            }
        }

        RegularToppingType topping;
        while ((topping = chooseFromList("Other toppings (0 when done):", RegularToppingType.values())) != null) {
            pizza.addTopping(new RegularTopping(topping));
        }

        Sauces sauce;
        while ((sauce = chooseFromList("Sauces (0 when done):", Sauces.values())) != null) {
            pizza.addTopping(new Sauce(sauce));
        }

        order.addItem(pizza);
        System.out.println("Pizza added.");
    }

    private static void addDrink(Order order) {
        String sizeMenu = """
            1) Small
            2) Medium
            3) Large
            Select a size: """;

        int choice = Console.promptForInt(sizeMenu);

        DrinkSize size;
        switch (choice) {
            case 1 -> size = DrinkSize.SMALL;
            case 2 -> size = DrinkSize.MEDIUM;
            case 3 -> size = DrinkSize.LARGE;
            default -> {
                System.out.println("Invalid size.");
                return;
            }
        }

        String flavor = Console.promptForString("Flavor: ");

        order.addItem(new Drink(size, flavor));
        System.out.println("Drink added.");
    }

    private static void addGarlicKnots(Order order) {
        int quantity = Console.promptForInt("How many garlic knots? ");

        order.addItem(new GarlicKnots(quantity));
        System.out.println("Garlic knots added.");
    }

    private static boolean checkout(Order order) {
        if (order.isEmpty()) {
            System.out.println("Your order is empty. Add a pizza, drink or garlic knots first.");
            return false;
        }

        System.out.println("===== ORDER DETAILS =====");
        System.out.println(order.getOrderDetails());

        char confirm = Console.promptForChar("Confirm order? (Y/N): ", "YN");

        if (confirm == 'Y') {
            ReceiptWriter.saveReceipt(order);
            System.out.println("Receipt saved. Thank you!");
        } else {
            order.clearOrder();
            System.out.println("Order canceled.");
        }

        return true; // either way, go back to the home screen
    }




}
