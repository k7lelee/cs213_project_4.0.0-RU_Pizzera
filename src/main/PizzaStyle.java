package main;

import main.enumerators.Crust;
import main.pizza_type.BBQChicken;
import main.pizza_type.BuildYourOwn;
import main.pizza_type.Deluxe;
import main.pizza_type.Meatzza;

public class PizzaStyle implements PizzaFactory {
    private final String style;

    public PizzaStyle(String style) {
        this.style = style;
    }

    public Pizza createDeluxe() {
        Pizza pizza = new Deluxe();
        if (style.equalsIgnoreCase("Chicago")) {
            pizza.setCrust(Crust.DEEP_DISH);
        }

        if (style.equalsIgnoreCase("New York")) {
            pizza.setCrust(Crust.BROOKLYN);
        }
        return pizza;
    }

    public Pizza createMeatzza() {
        Pizza pizza = new Meatzza();
        if (style.equalsIgnoreCase("Chicago")) {
            pizza.setCrust(Crust.STUFFED);
        }

        if (style.equalsIgnoreCase("New York")) {
            pizza.setCrust(Crust.HAND_TOSSED);
        }
        return pizza;
    }

    public Pizza createBBQChicken() {
        Pizza pizza = new BBQChicken();
        if (style.equalsIgnoreCase("Chicago")) {
            pizza.setCrust(Crust.PAN);
        }

        if (style.equalsIgnoreCase("New York")) {
            pizza.setCrust(Crust.THIN);
        }
        return pizza;
    }

    public Pizza createBuildYourOwn() {
        Pizza pizza = new BuildYourOwn();
        if (style.equalsIgnoreCase("Chicago")) {
            pizza.setCrust(Crust.PAN);
        }

        if (style.equalsIgnoreCase("New York")) {
            pizza.setCrust(Crust.HAND_TOSSED);
        }
        return pizza;
    }

    public String getStyle() {
        return style;
    }
}