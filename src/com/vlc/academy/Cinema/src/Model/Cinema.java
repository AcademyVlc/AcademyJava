package com.vlc.academy.Cinema.src.Model;

import com.vlc.academy.Cinema.src.Exceptions.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private static int roomSerial=0;

    private final String name;
    private double earnings;
    private final LocalTime openingTime,closureTime;

    private final List<Room> rooms=new ArrayList<>();
    private final List<Film> films=new ArrayList<>();
    private final List<Booking> bookings=new ArrayList<>();
    private final List<Screening> screenings=new ArrayList<>();


    //Default constructor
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

    public String getName() {
        return name;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Film> getFilms() {
        return films;
    }
    public List<Booking> getBookings() {
        return bookings;
    }

    public int getNumberOfRooms(){
        return rooms.size();
    }

    public double getEarnings() {
        return earnings;
    }

    public void addRoom(int seats) throws RoomTooSmallException {
        if(seats<20) throw new RoomTooSmallException();
        rooms.add(new Room(roomSerial++,seats,name));
    }

    public void addFilm(String name,int duration) throws WrongNameException, FilmTooShortException {

        if(name==null || name.isEmpty()) throw new WrongNameException();
        if(duration<10) throw new FilmTooShortException();
        films.add(new Film(name,duration));
    }

    public void scheduleScreening(int roomNumber, String filmName, LocalDateTime dateTime, double price) throws OccupiedRoomException, ClosedCinemaException, IllegalScreeningInput {

        Room room=getRoom(roomNumber);
        Film film=getFilm(filmName);
        if(film==null || room==null) throw new IllegalScreeningInput();
        if(!isOpen(dateTime.toLocalTime())) throw new ClosedCinemaException();

        if(room.isAvailableAt(dateTime)){

            Screening scr=new Screening(room,film,dateTime.toLocalTime(),dateTime.toLocalDate(),price);
            room.getScreenings().add(scr);
            screenings.add(scr);

        }else throw new OccupiedRoomException();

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

    public void addBooking(String groupLeaderName, Screening screening, int numOfPeople) throws NotEnoughSpaceException {

        if(getAvailableSeats(screening) < numOfPeople) throw new NotEnoughSpaceException();

        bookings.add(new Booking(groupLeaderName, screening,numOfPeople));

    }

    private static int getAvailableSeats(Screening screening) {
        return screening.getRoom().getAvailableSeats(screening);
    }

    public void payBooking(Booking booking) throws AlreadyPayedException {

        if(booking.isPayed()) throw new AlreadyPayedException();
        this.earnings+=booking.pay();

    }

    //Check if the cinema is open at specific time, if the cinema closes after midnight changes logic
    public boolean isOpen(LocalTime time){
     if(closureTime.isBefore(openingTime)){
         return time.isAfter(openingTime) || time.isBefore(closureTime);
     }
     else return time.isAfter(openingTime) && time.isBefore(closureTime);
    }

    @Override
    public String toString() {
    return "Cinema " + name;
    }
}
