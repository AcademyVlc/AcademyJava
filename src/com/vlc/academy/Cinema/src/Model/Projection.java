package com.vlc.academy.Cinema.src.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Projection {
    private final Room room;
    private final Film film;
    private final LocalDateTime startTimeAndDate;
    private final LocalDateTime endingTimeAndDate;
    private final double price;

    public Projection(Room room, Film film, LocalTime time,LocalDate date, double price) {
        this.room = room;
        this.film = film;
        this.price = price;
        this.startTimeAndDate=LocalDateTime.of(date,time);
        this.endingTimeAndDate=LocalDateTime.of(date,time).plusMinutes(film.getDurationInMinutes());
    }

    public Room getRoom() {
        return room;
    }

    public Film getFilm() {
        return film;
    }

    public LocalDateTime getStartTimeAndDate() {
        return startTimeAndDate;
    }

    public LocalDateTime getEndingTimeAndDate() {
        return endingTimeAndDate;
    }

    public double getPrice() {
        return price;
    }
}
