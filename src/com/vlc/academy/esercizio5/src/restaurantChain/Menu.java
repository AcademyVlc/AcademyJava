package com.vlc.academy.esercizio5.src.restaurantChain;

public class Menu {
    private final String name;
    private final double price;

    public Menu(String name, double price) {
        this.price = price;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
