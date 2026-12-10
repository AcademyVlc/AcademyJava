package com.vlc.academy.Cinema.src.Model;

public class Film {
    private final String name;
    private final int durationInMinutes;

    public Film(String name, int durationInMinutes) {
        this.name = name;
        this.durationInMinutes = durationInMinutes;
    }

    public String getName() {
        return name;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }
}
