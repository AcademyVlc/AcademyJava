package com.vlc.academy.Cinema.src.Model;

public class Booking {
    private final String groupLeaderName;
    private boolean payed;
    private Screening screening;
    private final int numOfPeople;

    public Booking(String groupLeaderName, Screening screening, int numOfPeople) {
        this.groupLeaderName = groupLeaderName;
        this.payed = false;
        this.screening = screening;
        this.numOfPeople=numOfPeople;
    }

    public boolean isPayed() {
        return payed;
    }

    public Screening getScreening() {
        return screening;
    }

    double pay(){
        this.payed=true;
        screening.getFilm().updateSales(numOfPeople);
        return screening.getPrice()*numOfPeople;

    }

    @Override
    public String toString() {
        return "Booking of " + groupLeaderName + " for " + screening.getFilm() + "(time:" + screening.getStartTimeAndDate() + ")";
    }

}
