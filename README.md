# Tran's Pizzeria (PIZZA-licious POS)

## Project Overview

This project is a Java-based command-line point-of-sale application for PIZZA-licious, a custom pizza shop. Customers can build an order with fully customized pizzas, drinks, and garlic knots, review the total, and have the order saved as a receipt.

Each completed order is saved as its own text file in a receipts folder, named by the date and time the order was placed.

## Features

- **Home Screen:** Start a new order or exit. The application keeps running until the user exits.
- **Custom Pizzas:** Choose a crust (thin, regular, thick, cauliflower) and a size (Personal 8", Medium 12", Large 16").
- **Toppings:** Add meats, cheeses, other toppings, and sauces, with the option to add extra meat or extra cheese.
- **Stuffed Crust:** Choose whether each pizza has a stuffed crust.
- **Add Drinks:** Choose a drink size and one of five flavors.
- **Add Garlic Knots:** Add garlic knots by quantity.
- **Running Summary:** Shows the item count and current total each time the order menu is displayed.
- **Checkout:** Displays every item with its price and the order total, then lets the user confirm or cancel.
- **Receipts:** Saves each confirmed order to the `receipts` folder as `yyyyMMdd-HHmmss.txt`.
- **Input Validation:** Invalid menu choices or non-numeric input ask the user again instead of crashing.

## Technologies Used

- Java
- ArrayList
- Enums
- Inheritance, abstract classes, and interfaces
- Polymorphism
- File I/O (FileWriter)
- Text file receipts
- LocalDateTime and DateTimeFormatter
- Object-Oriented Programming (OOP)

## How It Works

### Products

Every item on an order extends the abstract `Product` class, which requires a `getPrice()` and a `getDescription()` method.

- `Pizza` calculates its price from its size plus its toppings.
- `Drink` gets its price from its size.
- `GarlicKnots` calculates its price from the quantity.

### Toppings

`Toppings` is the parent class for `Meat`, `Cheese`, `RegularTopping`, and `Sauce`.

- Regular toppings and sauces are included, so they cost $0.
- `Meat` and `Cheese` override `getPrice(PizzaSize)` and use a `switch` on the pizza size to pick the price.
- An `extra` flag chooses between the regular price and the extra price.
- `Meat` and `Cheese` implement the `Premium` interface to mark them as premium toppings.

### Enums

Enums keep menu choices fixed so invalid values can't be entered.

- `PizzaSize` and `DrinkSize` store their own prices.
- `PizzaCrust`, `MeatType`, `CheeseType`, `RegularToppingType`, and `Sauces` list the available options.

### Order and Total

`Order` stores all products in an ArrayList. `getTotal()` loops through every product and adds up `getPrice()`. It works the same way for pizzas, drinks, and garlic knots because each product calculates its own price (polymorphism).

### Receipts

`ReceiptWriter` creates a file name from the current date and time (`yyyyMMdd-HHmmss.txt`) and writes the order details from `Order.getOrderDetails()` into the `receipts` folder.

### User Interface

`UserInterface` contains the home screen, order screen, and the menus for building pizzas, drinks, and garlic knots. `Console` handles user input and keeps asking until the input is valid.

## Pricing

| Item | Personal 8" / Small | Medium 12" / Medium | Large 16" / Large |
|---|---|---|---|
| Pizza (any crust) | $8.50 | $12.00 | $16.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra Meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra Cheese | $0.30 | $0.60 | $0.90 |
| Regular Toppings and Sauces | Included | Included | Included |
| Drink | $2.00 | $2.50 | $3.00 |

Garlic knots are $1.50 each. Stuffed crust has no extra charge.

## How to Run

1. Clone or download the project.
2. Open the project in IntelliJ IDEA or another Java IDE.
3. Make sure a `receipts` folder exists at the project root, next to `pom.xml`.
4. Run the `Main.java` file.
5. Follow the command-line prompts to navigate the application.

## Project Structure

- `Main.java` – Starts the application and opens the home screen.
- `UI/UserInterface.java` – Contains the screens and menus.
- `UI/Console.java` – Handles user input.
- `models/Order.java` – Stores the products, calculates the total, and builds the order details.
- `models/Products/Product.java` – Abstract parent class for everything that can be ordered.
- `models/Products/Pizza.java`, `Drink.java`, `GarlicKnots.java` – The products a customer can order.
- `models/Products/Toppings/` – `Toppings`, `Meat`, `Cheese`, `RegularTopping`, `Sauce`, and the `Premium` interface.
- `enums/` – `PizzaSize`, `DrinkSize`, `PizzaCrust`, `MeatType`, `CheeseType`, `RegularToppingType`, and `Sauces`.
- `util/ReceiptWriter.java` – Saves receipts to the `receipts` folder.
- `receipts/` – Stores one receipt file per completed order.

## Learning Objectives

This project demonstrates the use of:

- Classes, objects, and encapsulation.
- Inheritance, abstract classes, and interfaces.
- Polymorphism and method overriding.
- Enums with fields and methods.
- ArrayLists for storing objects.
- Loops, switch statements, and conditional statements.
- File writing and exception handling.
- Date and time formatting.
- Breaking a larger program into smaller, reusable classes and methods.

## Future Improvements

- Signature pizzas (such as Margherita and Veggie) that extend `Pizza`.
- Sides (red pepper and parmesan) added to an order.
- Removing individual items from an order.
