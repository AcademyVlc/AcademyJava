package com.vlc.academy.Cinema.src.Model;

import com.vlc.academy.Cinema.src.Exceptions.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private  int roomSerial=0;
    private final String name;
    private double earnings;
    private final LocalTime openingTime,closureTime;

    private final List<Room> rooms=new ArrayList<>();
    private final List<Film> filmsCatalogue =new ArrayList<>();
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

    public String getOpeningPeriod(){
        return openingTime +" - "+ closureTime;
    }
    public String getName() {
        return name;
    }
    public int getNumberOfRooms(){
        return rooms.size();
    }
    public List<Screening> getScreenings() {
        return screenings;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
    public double getEarnings() {
        return earnings;
    }

    public void addRoom(int seats) throws RoomTooSmallException {
        if(seats<20) throw new RoomTooSmallException();
        rooms.add(new Room(roomSerial++,seats,name));
    }

    public List<Film> getFilmsCatalogue() {
        return filmsCatalogue;
    }

    public boolean isThisFilmInCatalogue(String filmName){
        return filmsCatalogue
                .stream()
                .anyMatch(fil->fil.getName().equals(filmName));
    }

    public void addToCatalogue (Film film){
        filmsCatalogue.add(film);
    }


    public void scheduleScreening(int roomNumber, Film film, LocalDateTime dateTime, double price) throws OccupiedRoomException, ClosedCinemaException, IllegalScreeningInput {

        Room room=getRoom(roomNumber);
        if(!filmsCatalogue.contains(film) || room==null || price<0) throw new IllegalScreeningInput();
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

    //Returns the screening playing at that moment in the room
    public Screening getScreeningAt(LocalDateTime localDateTime,int roomNum){
       List<Screening> screenings=rooms.get(roomNum).getScreenings();

       for(Screening s:screenings){
           if(isWithinRange(localDateTime,s.getStartTimeAndDate(),s.getEndingTimeAndDate()))  return s;
       }

       return null;
    }

    //checks if target time is between start and end
    public static boolean isWithinRange(LocalDateTime target, LocalDateTime start, LocalDateTime end) {
        return !target.isBefore(start) && !target.isAfter(end);
    }


    public void addBooking(String groupLeaderName, Screening screening, int numOfPeople) throws NotEnoughSpaceException, WrongNameException, NegativePeopleException {

        if(groupLeaderName==null || groupLeaderName.isEmpty()) throw new WrongNameException();
        if(numOfPeople<1) throw new NegativePeopleException();
        if(getAvailableSeats(screening) < numOfPeople) throw new NotEnoughSpaceException();


        bookings.add(new Booking(groupLeaderName, screening,numOfPeople));
        screening.takeSeats(numOfPeople);
    }

    private static int getAvailableSeats(Screening screening) {
        Room room=screening.getRoom();

        return room.getAvailableSeats(screening);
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
