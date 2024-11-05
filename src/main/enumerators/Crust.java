package main.enumerators;

public enum Crust {
    DEEP_DISH("Chicago"),
    PAN("Chicago"),
    STUFFED("Chicago"),

    BROOKLYN("New York"),
    THIN("New York"),
    HAND_TOSSED("New York");

    private final String style;

    Crust(String style) {
        this.style = style;
    }

    public String getStyle() {
        return style;
    }
}