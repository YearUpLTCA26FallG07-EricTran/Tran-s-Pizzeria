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

            switch (choice) {
                case 1 -> starNewOrder();
                case 0 -> System.out.println("Closing POS system");
                default -> System.out.println("Invalid option.");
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
            showOrderSummary(order);
            choice = Console.promptForInt(menu);
            switch (choice) {
                case 1 -> addPizza(order);
                case 2 -> addDrink(order);
                case 3 -> addGarlicKnots(order);
                case 4 -> {
                    if (checkout(order)) return;
                }
                case 0 -> order.clearOrder();
                default -> System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static PizzaCrust chooseCrust() {
        String menu = """
                Select your crust:
                1) Thin
                2) Regular
                3) Thick
                4) Cauliflower
                0) Cancel
                Select an option: """;
        while (true) {
            switch (Console.promptForInt(menu)) {
                case 1 -> { return PizzaCrust.THIN; }
                case 2 -> { return PizzaCrust.REGULAR; }
                case 3 -> { return PizzaCrust.THICK; }
                case 4 -> { return PizzaCrust.CAULIFLOWER; }
                case 0 -> { return null; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static PizzaSize chooseSize() {
        String menu = """
                Pizza size:
                1) Personal 8"
                2) Medium 12"
                3) Large 16"
                0) Cancel
                Select an option: """;
        while (true) {
            switch (Console.promptForInt(menu)) {
                case 1 -> { return PizzaSize.PERSONAL; }
                case 2 -> { return PizzaSize.MEDIUM; }
                case 3 -> { return PizzaSize.LARGE; }
                case 0 -> { return null; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static MeatType chooseMeat() {
        String menu = """
                Meat:
                1) Pepperoni
                2) Sausage
                3) Ham
                4) Bacon
                5) Chicken
                6) Meatball
                0) Done
                Select an option: """;
        while (true) {
            switch (Console.promptForInt(menu)) {
                case 1 -> { return MeatType.PEPPERONI; }
                case 2 -> { return MeatType.SAUSAGE; }
                case 3 -> { return MeatType.HAM; }
                case 4 -> { return MeatType.BACON; }
                case 5 -> { return MeatType.CHICKEN; }
                case 6 -> { return MeatType.MEATBALL; }
                case 0 -> { return null; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static CheeseType chooseCheese() {
        String menu = """
                Cheese:
                1) Mozzarella
                2) Parmesan
                3) Ricotta
                4) Goat cheese
                5) Feta
                0) Done
                Select an option: """;
        while (true) {
            switch (Console.promptForInt(menu)) {
                case 1 -> { return CheeseType.MOZZARELLA; }
                case 2 -> { return CheeseType.PARMESAN; }
                case 3 -> { return CheeseType.RICOTTA; }
                case 4 -> { return CheeseType.GOAT_CHEESE; }
                case 5 -> { return CheeseType.FETA; }
                case 0 -> { return null; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static RegularToppingType chooseRegularTopping() {
        String menu = """
                Other toppings:
                1) Onions
                2) Mushrooms
                3) Bell peppers
                4) Olives
                5) Tomatoes
                6) Spinach
                7) Basil
                8) Pineapple
                9) Anchovies
                0) Done
                Select an option: """;
        while (true) {
            switch (Console.promptForInt(menu)) {
                case 1 -> { return RegularToppingType.ONIONS; }
                case 2 -> { return RegularToppingType.MUSHROOMS; }
                case 3 -> { return RegularToppingType.BELL_PEPPERS; }
                case 4 -> { return RegularToppingType.OLIVES; }
                case 5 -> { return RegularToppingType.TOMATOES; }
                case 6 -> { return RegularToppingType.SPINACH; }
                case 7 -> { return RegularToppingType.BASIL; }
                case 8 -> { return RegularToppingType.PINEAPPLE; }
                case 9 -> { return RegularToppingType.ANCHOVIES; }
                case 0 -> { return null; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static Sauces chooseSauce() {
        String menu = """
                Sauces:
                1) Marinara
                2) Alfredo
                3) Pesto
                4) BBQ
                5) Buffalo
                6) Olive oil
                0) Done
                Select an option: """;
        while (true) {
            switch (Console.promptForInt(menu)) {
                case 1 -> { return Sauces.MARINARA; }
                case 2 -> { return Sauces.ALFREDO; }
                case 3 -> { return Sauces.PESTO; }
                case 4 -> { return Sauces.BBQ; }
                case 5 -> { return Sauces.BUFFALO; }
                case 6 -> { return Sauces.OLIVE_OIL; }
                case 0 -> { return null; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void addPizza(Order order) {
        PizzaCrust crust = chooseCrust();
        if (crust == null) return;

        PizzaSize size = chooseSize();
        if (size == null) return;

        Pizza pizza = new Pizza(size, crust);

        MeatType meat;
        while ((meat = chooseMeat()) != null) {
            pizza.addTopping(new Meat(meat, false));
            if (Console.promptForChar("Extra " + meat + "? (Y/N): ", "YN") == 'Y') {
                pizza.addTopping(new Meat(meat, true));
            }
        }

        CheeseType cheese;
        while ((cheese = chooseCheese()) != null) {
            pizza.addTopping(new Cheese(cheese, false));
            if (Console.promptForChar("Extra " + cheese + "? (Y/N): ", "YN") == 'Y') {
                pizza.addTopping(new Cheese(cheese, true));
            }
        }

        RegularToppingType topping;
        while ((topping = chooseRegularTopping()) != null) {
            pizza.addTopping(new RegularTopping(topping));
        }

        Sauces sauce;
        while ((sauce = chooseSauce()) != null) {
            pizza.addTopping(new Sauce(sauce));
        }

        if (Console.promptForChar("Would you like stuffed crust? (Y/N): ", "YN") == 'Y') {
            pizza.setStuffedCrust(true);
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

        String flavor = chooseFlavor();
        if (flavor == null) return;
        order.addItem(new Drink(size, flavor));
        System.out.println("Drink added.");
    }

    private static String chooseFlavor() {
        String menu = """
            Select a flavor:
            1) Coke
            2) Diet Coke
            3) Sprite
            4) Root Beer
            5) Lemonade
            0) Cancel
            Select an option: """;
        while (true) {
            switch (Console.promptForInt(menu)) {
                case 1 -> { return "Coke"; }
                case 2 -> { return "Diet Coke"; }
                case 3 -> { return "Sprite"; }
                case 4 -> { return "Root Beer"; }
                case 5 -> { return "Lemonade"; }
                case 0 -> { return null; }
                default -> System.out.println("Invalid option.");
            }
        }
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

    private static void showOrderSummary(Order order) {
        System.out.println("\nItems: " + order.getProducts().size());
        System.out.println("Current Total: $" + String.format("%.2f", order.getTotal()));
    }
}