package main.models;

import java.util.ArrayList;

public abstract class Pizza {
    private ArrayList<Toppings> toppings;
    private Crust crust;
    private Size size;

    public Pizza() {
        toppings = new ArrayList<>();
    }

    public abstract double price();

    // Getters and Setters
    public ArrayList<Toppings> getToppings() {
        return toppings;
    }

    public void setToppings(ArrayList<Toppings> toppings) {
        this.toppings = toppings;
    }

    public Crust getCrust() {
        return crust;
    }

    public void setCrust(Crust crust) {
        this.crust = crust;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }
}
