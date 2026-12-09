package com.vlc.academy.esercizio6.src.trail;

public class Location {
    private static int positionSerial=0;
    private final String name;
    private final int position;

    public Location(String name) {
        this.name = name;
        position = positionSerial++;
    }

    public String getName(){
        return name;
    }

    public int getOrderNum(){
        return position;
    }
}
