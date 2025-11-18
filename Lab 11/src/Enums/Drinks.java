package Enums;

public enum Drinks {
    DOBRI_COLA("Dobri Cola", 5.5),
    DOBRI_LIME("Dobri Lime", 5.0),
    DOBRI_APELSIN("Dobri Apelsin", 4.8);

    private final String name;
    private final double price;

    Drinks(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
