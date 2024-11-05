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
        pizza.setCrust(getCrustStyle("Deluxe"));
        return pizza;
    }

    public Pizza createMeatzza() {
        Pizza pizza = new Meatzza();
        pizza.setCrust(getCrustStyle("Meatzza"));
        return pizza;
    }

    public Pizza createBBQChicken() {
        Pizza pizza = new BBQChicken();
        pizza.setCrust(getCrustStyle("BBQChicken"));
        return pizza;
    }

    public Pizza createBuildYourOwn() {
        Pizza pizza = new BuildYourOwn();
        pizza.setCrust(getCrustStyle("BuildYourOwn"));
        return pizza;
    }

    private Crust getCrustStyle(String pizzaType) {
        return switch (pizzaType) {
            case "Meatzza" -> style.equalsIgnoreCase("Chicago") ? Crust.STUFFED : Crust.HAND_TOSSED;
            case "BBQChicken" -> style.equalsIgnoreCase("Chicago") ? Crust.PAN : Crust.THIN;
            case "BuildYourOwn" -> style.equalsIgnoreCase("Chicago") ? Crust.PAN : Crust.HAND_TOSSED;
            default -> style.equalsIgnoreCase("Chicago") ? Crust.DEEP_DISH : Crust.BROOKLYN;
        };
    }

    public String getStyle() {
        return style;
    }
}