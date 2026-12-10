package com.vlc.academy.Cinema.src.Model;

public class Booking {
    private final String groupLeaderName;
    private boolean payed;
    private Projection projection;
    private final int numOfPeople;

    public Booking(String groupLeaderName, Projection projection,int numOfPeople) {
        this.groupLeaderName = groupLeaderName;
        this.payed = false;
        this.projection = projection;
        this.numOfPeople=numOfPeople;
    }

    double pay(){
        this.payed=true;
        return projection.getPrice()*numOfPeople;
    }

    public boolean isPayed() {
        return payed;
    }
}
