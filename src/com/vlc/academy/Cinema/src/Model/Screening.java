package com.vlc.academy.Cinema.src.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Screening {
    private final Room room;
    private final Film film;
    private final LocalDateTime startTimeAndDate;
    private final LocalDateTime endingTimeAndDate;
    private final double price;
    private int availableSeats;

    public Screening(Room room, Film film, LocalTime time, LocalDate date, double price) {
        this.room = room;
        this.film = film;
        this.price = price;
        this.startTimeAndDate=LocalDateTime.of(date,time);
        this.endingTimeAndDate=LocalDateTime.of(date,time).plusMinutes(film.getDurationInMinutes());
        this.availableSeats=room.getTotalSeats();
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

    public int getAvailableSeats() {
        return availableSeats;
    }

    void takeSeats(int peopleNum){
        availableSeats -= peopleNum;
    }



    @Override
    public String toString() {
        return "Screening of " + film + " of Room " + room.getRoomNumber() + " of Cinema " + room.getCinemaName()
                + "(time:" + startTimeAndDate + ")";
    }
}
