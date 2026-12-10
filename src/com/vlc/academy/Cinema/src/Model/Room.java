package com.vlc.academy.Cinema.src.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private final int roomNumber;
    private final int totalSeats;
    private int occupiedSeats;
    private List<Projection> projections=new ArrayList<>();

    public Room(int roomNumber, int totalSeats) {
        this.roomNumber = roomNumber;
        this.totalSeats = totalSeats;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getOccupiedSeats() {
        return occupiedSeats;
    }

    public boolean isAvaibleAt(LocalDateTime dateTime) {

        Projection match=projections
                .stream()
                .filter(projection -> isWithinRange(dateTime,projection.getStartTimeAndDate(),projection.getEndingTimeAndDate()))
                .findFirst().orElse(null);
        return match == null;
    }

    public static boolean isWithinRange(LocalDateTime target, LocalDateTime start, LocalDateTime end) {
        return !target.isBefore(start) && !target.isAfter(end);
    }

    public List<Projection> getProjections() {
        return projections;
    }

    public int getAvaibleSeats(){
        return totalSeats-occupiedSeats;
    }

    public void occupySeats(int numOfSeats){
        occupiedSeats+=numOfSeats;
    }
}
