package main.pizza_type;

import main.Pizza;
import main.enumerators.Toppings;

public class BBQChicken extends Pizza {

    public BBQChicken() {
        super();
        getToppings().add(Toppings.BBQ_CHICKEN);
        getToppings().add(Toppings.GREEN_PEPPER);
        getToppings().add(Toppings.PROVOLONE);
        getToppings().add(Toppings.CHEDDAR);
    }

    public double price() {
        return switch (getSize()) {
            case SMALL -> 14.99;
            case MEDIUM -> 16.99;
            case LARGE -> 19.99;
        };
    }
}