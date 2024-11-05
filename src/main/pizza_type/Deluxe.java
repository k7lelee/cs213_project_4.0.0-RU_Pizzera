package main.pizza_type;

import main.Pizza;
import main.enumerators.Toppings;

public class Deluxe extends Pizza {

    public Deluxe() {
        super();
        getToppings().add(Toppings.SAUSAGE);
        getToppings().add(Toppings.PEPPERONI);
        getToppings().add(Toppings.GREEN_PEPPER);
        getToppings().add(Toppings.ONION);
        getToppings().add(Toppings.MUSHROOM);
    }

    public double price() {

        return switch (getSize()) {
            case SMALL -> 16.99;
            case MEDIUM -> 18.99;
            case LARGE -> 20.99;
        };
    }
}