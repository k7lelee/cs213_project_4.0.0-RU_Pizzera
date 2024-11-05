package main.pizza_type;

import main.Pizza;
import main.enumerators.Toppings;

public class BuildYourOwn extends Pizza {

    public BuildYourOwn() {
        super();
    }

    public double price() {
        double price = switch (getSize()) {
            case SMALL -> 8.99;
            case MEDIUM -> 10.99;
            case LARGE -> 12.99;
        };

        price += getToppings().size() * 1.69;

        return price;
    }
}