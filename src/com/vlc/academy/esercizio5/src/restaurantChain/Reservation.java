package com.vlc.academy.esercizio5.src.restaurantChain;

import java.util.List;

public class Reservation {
    private final String representativeName;
    private final int customersNumber;
    private boolean ordered,payed;
    private List<Menu> orderedMenus;
    private final Restaurant restaurant;

    public Reservation(String representativeName, int customersNumber,Restaurant restaurant) {
        this.representativeName = representativeName;
        this.customersNumber = customersNumber;
        this.ordered = false;
        this.payed = false;
        this.restaurant = restaurant;
    }

    public String getRepresentativeName() {
        return representativeName;
    }

    public int getCustomersNumber() {
        return customersNumber;
    }

    public boolean hasOrdered() {return ordered;}

    public void setAnOrder(List<Menu> menu) {
        this.ordered = true;
        this.orderedMenus = menu;
    }

    public double getTotalMenusPrice(){
       return  orderedMenus
                .stream()
                .mapToDouble(Menu::getPrice)
                .sum();
    }

    public boolean isPayed() {
        return payed;
    }

    public void payForAllOrderedMenus() {
        payed=true;
        restaurant.updateIncome(getTotalMenusPrice());
    }
}
