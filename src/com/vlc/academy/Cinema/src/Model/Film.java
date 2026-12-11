package com.vlc.academy.Cinema.src.Model;

public class Film {
    private final String name;
    private final int durationInMinutes;
    private int numOfSales;

    public Film(String name, int durationInMinutes) {
        this.name = name;
        this.durationInMinutes = durationInMinutes;
        this.numOfSales=0;
    }

    public String getName() {
        return name;
    }

    public int getNumOfSales() {
        return numOfSales;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void updateSales(int num){
        this.numOfSales+=num;
    }


    @Override
    public String toString() {
        return name;
    }
}
