package com.vlc.academy.Cinema.src.Service;

import com.vlc.academy.Cinema.src.Exceptions.IllegalTimeRangeException;
import com.vlc.academy.Cinema.src.Model.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CentralManagement {
    private List<Cinema> cinemas=new ArrayList<>();

    public void addCinema(String name){
        cinemas.add(new Cinema(name));
    }

    public void addCinema(String name, LocalTime openingTime, LocalTime closureTime) throws IllegalTimeRangeException {
        if(
                closureTime.isAfter(LocalTime.of(23,59))
                || openingTime.isBefore(LocalTime.of(12,0))
                || openingTime.isAfter(closureTime)
        )
            throw new IllegalTimeRangeException();

        cinemas.add(new Cinema(name,openingTime,closureTime));
    }

    //TODO
    public LinkedList<Cinema> getCinemasByEarning(){
        return null;
    }

    //TODO
    public LinkedList<Cinema> getCinemasByEarning(LocalDateTime start,LocalDateTime end){
        return null;
    }

    //TODO
    public String getCinemasbyNumOfBookings(){
        return null;


    }



}
