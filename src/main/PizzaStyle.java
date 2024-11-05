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

    public static String crustStyle(Crust crust) {
        return switch (crust) {
            case DEEP_DISH, PAN, STUFFED -> "Chicago";
            case BROOKLYN, THIN, HAND_TOSSED -> "New York";
            default -> throw new IllegalArgumentException("Unknown Crust Type: " + crust);
        };
    }

    private Crust getCrustForPizza(String pizzaType) {
        return switch (pizzaType) {
            case "Deluxe" -> style.equalsIgnoreCase("Chicago") ? Crust.DEEP_DISH : Crust.BROOKLYN;
            case "Meatzza" -> style.equalsIgnoreCase("Chicago") ? Crust.STUFFED : Crust.HAND_TOSSED;
            case "BBQChicken" -> style.equalsIgnoreCase("Chicago") ? Crust.PAN : Crust.THIN;
            case "BuildYourOwn" -> style.equalsIgnoreCase("Chicago") ? Crust.PAN : Crust.HAND_TOSSED;
            default -> throw new IllegalArgumentException("Unknown Pizza Type: " + pizzaType);
        };
    }

    public Pizza createDeluxe() {
        Pizza pizza = new Deluxe();
        pizza.setCrust(getCrustForPizza("Deluxe"));
        return pizza;
    }

    public Pizza createMeatzza() {
        Pizza pizza = new Meatzza();
        pizza.setCrust(getCrustForPizza("Meatzza"));
        return pizza;
    }

    public Pizza createBBQChicken() {
        Pizza pizza = new BBQChicken();
        pizza.setCrust(getCrustForPizza("BBQChicken"));
        return pizza;
    }

    public Pizza createBuildYourOwn() {
        Pizza pizza = new BuildYourOwn();
        pizza.setCrust(getCrustForPizza("BuildYourOwn"));
        return pizza;
    }
}