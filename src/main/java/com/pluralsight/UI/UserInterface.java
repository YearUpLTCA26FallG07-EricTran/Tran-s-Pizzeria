package com.pluralsight.UI;

import com.pluralsight.models.Order;

public class UserInterface {



    public static void displayHomeScreen() {

        private Order order;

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
                case 1 -> addPizza();
                case 2 -> addDrink();
                case 3 -> addGarlicKnots();
                case 4 -> {
                    if (checkout()) return;
                }
                case 0 -> order = null;
                default -> System.out.println("Invalid");
            }
        } while (choice != 0 );
    }

    private static void addPizza() {

    }

    private static void addDrink () {

    }

    private static void addGarlicKnots() {

    }

    private static boolean checkout() {
        return false;
    }




}
