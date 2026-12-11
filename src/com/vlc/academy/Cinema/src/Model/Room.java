package com.vlc.academy.Cinema.src.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private final int roomNumber;
    private final int totalSeats;
    private final List<Screening> screenings =new ArrayList<>();
    private final String cinemaName;

    //room are identified by the roomNumber
    public Room(int roomNumber, int totalSeats,String cinemaName) {
        this.roomNumber = roomNumber;
        this.totalSeats = totalSeats;
        this.cinemaName=cinemaName;
    }

    public String getCinemaName() {
        return cinemaName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }


    //checks if the room is available at given time
    public boolean isAvailableAt(LocalDateTime dateTime) {

        Screening match= screenings
                .stream()
                .filter(screening -> isWithinRange(dateTime, screening.getStartTimeAndDate(), screening.getEndingTimeAndDate()))
                .findFirst().orElse(null);
        return match == null;
    }

    //checks if target time is between start and end
    public static boolean isWithinRange(LocalDateTime target, LocalDateTime start, LocalDateTime end) {
        return !target.isBefore(start) && !target.isAfter(end);
    }


    public int getAvailableSeats(Screening screening){
        return totalSeats-screening.getTakenSeats();
    }


    public void takeSeats(int numOfSeats, Screening screening){
        screening.addTakenSeats(numOfSeats);
    }

    @Override
    public String toString() {
        return "Room number " + roomNumber + " of Cinema " + cinemaName;
    }
}
