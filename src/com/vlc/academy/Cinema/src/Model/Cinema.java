package com.vlc.academy.Cinema.src.Model;

import com.vlc.academy.Cinema.src.Exceptions.AlreadyPayedException;
import com.vlc.academy.Cinema.src.Exceptions.NotEnoughSpaceException;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private static int roomSerial=0;

    private final String name;
    private double earnings;
    private LocalTime openingTime,closureTime;

    private List<Room> rooms=new ArrayList<>();
    private List<Film> films=new ArrayList<>();
    private List<Booking> bookings=new ArrayList<>();


    public Cinema(String name) {
        this.name = name;
        this.earnings=0.0;
        this.openingTime=LocalTime.of(12,0);
        this.closureTime=LocalTime.of(23,59);
    }

    public Cinema(String name,LocalTime openingTime,LocalTime closureTime){
        this.name = name;
        this.earnings=0.0;
        this.openingTime=openingTime;
        this.closureTime=closureTime;
    }

    public void addRoom(int seats){
        rooms.add(new Room(roomSerial++,seats));
    }

    public int getNumberOfRooms(){
        return rooms.size();
    }

    public double getEarnings() {
        return earnings;
    }

    public void addFilm(String name,int duration){
        films.add(new Film(name,duration));
    }

    public void scheduleProjection(int roomNumber, String filmName, LocalDateTime dateTime, double price){

        Room room=getRoom(roomNumber);
        Film film=getFilm(filmName);

        if(room.isAvaibleAt(dateTime)){

            room.getProjections().add(new Projection(room,film,dateTime.toLocalTime(),dateTime.toLocalDate(),price));

        }

    }

    public Room getRoom(int roomNumber){
       return rooms
               .stream()
               .filter(room->room.getRoomNumber()==roomNumber)
               .findFirst().orElse(null);
    }

    public Film getFilm(String filmName){
        return films
                .stream()
                .filter(film->film.getName().equals(filmName))
                .findFirst().orElse(null);
    }

    public void addBooking(String groupLeaderName, Projection projection,int numOfPeople) throws NotEnoughSpaceException {

        if(projection.getRoom().getAvaibleSeats()<numOfPeople) throw new NotEnoughSpaceException();

        bookings.add(new Booking(groupLeaderName,projection,numOfPeople));

    }

    public void payBooking(Booking booking) throws AlreadyPayedException {

        if(booking.isPayed()) throw new AlreadyPayedException();
        this.earnings+=booking.pay();

    }



}
