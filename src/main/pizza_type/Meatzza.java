package main.pizza_type;

import main.Pizza;
import main.enumerators.Toppings;

public class Meatzza extends Pizza {

    public Meatzza() {
        super();
        getToppings().add(Toppings.SAUSAGE);
        getToppings().add(Toppings.PEPPERONI);
        getToppings().add(Toppings.BEEF);
        getToppings().add(Toppings.HAM);
    }

    public double price() {
        return switch (getSize()) {
            case SMALL -> 17.99;
            case MEDIUM -> 19.99;
            case LARGE -> 21.99;
        };
    }
}