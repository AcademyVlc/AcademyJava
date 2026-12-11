package com.vlc.academy.Cinema.src.Test;

import com.vlc.academy.Cinema.src.Exceptions.*;
import com.vlc.academy.Cinema.src.Model.Cinema;
import com.vlc.academy.Cinema.src.Model.Film;
import com.vlc.academy.Cinema.src.Model.Screening;
import com.vlc.academy.Cinema.src.Service.CentralManagement;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Test {

    public static void main(String[] args) {
        CentralManagement CentralMng=new CentralManagement();

        System.out.println("------------Cinema Basics------------");
        System.out.println("\nPopulating with cinemas...\n");
        try {
            CentralMng.addCinema("Eliseo");
            CentralMng.addCinema("Reposi", LocalTime.of(19,0),LocalTime.of(2,0));
            CentralMng.addCinema("Massimo", LocalTime.of(16,0),LocalTime.of(23,0));
        } catch (WrongNameException | DuplicateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Trying to add a duplicate and a null:");
        try {
            CentralMng.addCinema("Eliseo",LocalTime.of(22,0),LocalTime.of(4,0));
        } catch (WrongNameException | DuplicateException e) {
            System.out.println(e.getMessage());
        }

        try {
            CentralMng.addCinema(null);
        } catch (WrongNameException | DuplicateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nPrinting my cinemas:");
        System.out.println(CentralMng.getCinemas());

        System.out.println("\nSearching for cinema Reposi:");
        System.out.println(CentralMng.getCinemaByName("Reposi"));

        System.out.println("Searching for a cinema that doesn't exist:");
        System.out.println(CentralMng.getCinemaByName("dfgsdfhsdf"));


        //DEBUG STUFF IGNORE THIS, WILL ADD IN THE FINAL PART OF THE MAIN

//        System.out.println(CentralMng.getCinemasByEarning());
//        System.out.println(CentralMng.getBestSeller());
//        System.out.println(CentralMng.getBestSellerString());
//        System.out.println(CentralMng.getCinemasByNumOfBookings());
//        System.out.println(CentralMng.allCinemasWithThisFilm("La sirenetta"));

        System.out.println("\n------------Cinema rooms & films------------ \n");

        Cinema eliseo=CentralMng.getCinemaByName("Eliseo");
        Cinema reposi=CentralMng.getCinemaByName("Reposi");
        Cinema massimo=CentralMng.getCinemaByName("Massimo");

        System.out.println("Opening period Eliseo:");
        System.out.println(eliseo.getOpeningPeriod());
        System.out.println("\nPopulating Cinemas with Rooms...\n");

        try {
            eliseo.addRoom(30);
            eliseo.addRoom(25);
            eliseo.addRoom(50);
        } catch (RoomTooSmallException e) {
            System.out.println(e.getMessage());
        }

        try {
            reposi.addRoom(30);
            reposi.addRoom(30);
        } catch (RoomTooSmallException e) {
            System.out.println(e.getMessage());
        }

        try {
            massimo.addRoom(150);
        } catch (RoomTooSmallException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Trying to add a room with 10 seats:");
        try {
            massimo.addRoom(10);
        } catch (RoomTooSmallException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nHow many rooms does " + eliseo +" have?");
        System.out.println(eliseo.getNumberOfRooms());

        System.out.println("How many rooms does " + reposi +" have?");
        System.out.println(reposi.getNumberOfRooms());

        System.out.println("How many rooms does " + massimo +" have?");
        System.out.println(massimo.getNumberOfRooms());

        System.out.println("\nPopulating with films...\n");

        //If i want i can create a film with illegal duration but it will be rejected by central management
        Film f1=new Film("Happy Feet",84);
        Film f2=new Film("Terminator",80);
        Film f3=new Film("La sirenetta",77);
        Film f4=new Film("Jurassic Park",89);
        Film f5=new Film("Il signore degli anelli",120);
        Film f6=new Film("Shrek",90);
        Film f7=new Film("Avengers Endgame",100);
        Film f8=new Film("Conversation with friends",69);
        Film f9=new Film("Dummy Film",2);
        Film f10=new Film(null,66);

        try {
            CentralMng.registerFilm(f1);
            CentralMng.registerFilm(f2);
            CentralMng.registerFilm(f3);
            CentralMng.registerFilm(f4);
            CentralMng.registerFilm(f5);
            CentralMng.registerFilm(f6);
            CentralMng.registerFilm(f7);
            CentralMng.registerFilm(f8);
        } catch (WrongNameException | FilmDurationException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Trying to add an illegal film:");
        try {
            CentralMng.registerFilm(f9);
        } catch (WrongNameException | FilmDurationException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Trying to add an illegal film:");
        try {
            CentralMng.registerFilm(f10);
        } catch (WrongNameException | FilmDurationException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nLooking for Shrek:");
        System.out.println(CentralMng.getFilmByName("Shrek"));

        System.out.println("\n");
        System.out.println(eliseo+ " catalogue:");
        System.out.println(eliseo.getFilmsCatalogue());

        System.out.println("\nAdding some films to my cinemas catalogues...\n");

        try {
            CentralMng.addFilmToCinemaCatalogue(f1,eliseo);
            CentralMng.addFilmToCinemaCatalogue(f2,eliseo);
            CentralMng.addFilmToCinemaCatalogue(f3,eliseo);
            CentralMng.addFilmToCinemaCatalogue(f4,eliseo);
            CentralMng.addFilmToCinemaCatalogue(f5,eliseo);
            CentralMng.addFilmToCinemaCatalogue(f6,eliseo);

            CentralMng.addFilmToCinemaCatalogue(f1,reposi);
            CentralMng.addFilmToCinemaCatalogue(f3,reposi);
            CentralMng.addFilmToCinemaCatalogue(f5,reposi);
            CentralMng.addFilmToCinemaCatalogue(f7,reposi);

            CentralMng.addFilmToCinemaCatalogue(f2,massimo);
            CentralMng.addFilmToCinemaCatalogue(f4,massimo);
            CentralMng.addFilmToCinemaCatalogue(f6,massimo);
            CentralMng.addFilmToCinemaCatalogue(f8,massimo);

        } catch (WrongNameException | FilmDurationException | FilmNotInCatalogueException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTrying to add two fake films to a Cinema Catalogue");


        try {
            CentralMng.addFilmToCinemaCatalogue(f9,eliseo);
        } catch (WrongNameException | FilmNotInCatalogueException | FilmDurationException e) {
            System.out.println(e.getMessage());
        }

        try {
            CentralMng.addFilmToCinemaCatalogue(f10,eliseo);
        } catch (WrongNameException | FilmNotInCatalogueException | FilmDurationException e) {
            System.out.println(e.getMessage());
        }


        System.out.println("\n");
        System.out.println(eliseo+ " catalogue:");
        System.out.println(eliseo.getFilmsCatalogue());

        System.out.println("\n");
        System.out.println(reposi+ " catalogue:");
        System.out.println(reposi.getFilmsCatalogue());

        System.out.println("\n");
        System.out.println(massimo+ " catalogue:");
        System.out.println(massimo.getFilmsCatalogue());


        System.out.println("\n------------Screenings------------ \n");

        System.out.println("Populating my cinemas with some screenings...");

        LocalDate date_11_12_26=LocalDate.of(2026,12,11);
        LocalDate date_12_12_26=LocalDate.of(2026,12,12);
        LocalDate date_13_12_26=LocalDate.of(2026,12,13);
        LocalTime time_21_30=LocalTime.of(21,30);
        LocalTime time_22_00=LocalTime.of(22,0);
        LocalTime time_6_30=LocalTime.of(6,30);
        LocalTime time_17_15=LocalTime.of(17,15);


        try {
            eliseo.scheduleScreening(0,f1,LocalDateTime.of(date_11_12_26,time_21_30),8.50);
            eliseo.scheduleScreening(1,f2,LocalDateTime.of(date_12_12_26,time_17_15),10);
            eliseo.scheduleScreening(2,f1,LocalDateTime.of(date_11_12_26,time_21_30),8.50);
            reposi.scheduleScreening(0,f5,LocalDateTime.of(date_11_12_26,time_21_30),8.50);

        } catch (OccupiedRoomException | IllegalScreeningInput | ClosedCinemaException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTrying to add a screening when a film is already playing:");
        try {
            eliseo.scheduleScreening(2,f5,LocalDateTime.of(date_11_12_26,time_22_00),8.50);
        } catch (OccupiedRoomException | ClosedCinemaException | IllegalScreeningInput e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTrying to add a screening to a non existing room:");
        try {
            massimo.scheduleScreening(2,f6,LocalDateTime.of(date_11_12_26,time_22_00),8.50);
        } catch (OccupiedRoomException | ClosedCinemaException | IllegalScreeningInput e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTrying to add a screening of a film not in that cinema catalogue:");
        try {
            massimo.scheduleScreening(0,f5,LocalDateTime.of(date_11_12_26,time_22_00),8.50);
        } catch (OccupiedRoomException | ClosedCinemaException | IllegalScreeningInput e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTrying to add a screening when the cinema is closed:");
        try {
            massimo.scheduleScreening(0,f6,LocalDateTime.of(date_11_12_26,time_6_30),8.50);
        } catch (OccupiedRoomException | ClosedCinemaException | IllegalScreeningInput e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTrying to add a screening with negative price");
        try {
            massimo.scheduleScreening(0,f6,LocalDateTime.of(date_13_12_26,time_22_00),-8.50);
        } catch (OccupiedRoomException | ClosedCinemaException | IllegalScreeningInput e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nScreenings of " + eliseo);
        System.out.println(eliseo.getScreenings());

        System.out.println();

        System.out.println("\n------------Bookings------------ \n");

        System.out.println("Booking some films...");

        Screening scr1=eliseo.getScreeningAt(LocalDateTime.of(date_11_12_26,time_22_00),0);

        try {
            eliseo.addBooking("Marco",scr1,10);
            eliseo.addBooking("Sofia",scr1,15);
        } catch (NotEnoughSpaceException | WrongNameException | NegativePeopleException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("How many avaible seats for " + scr1 + "?");
        System.out.println(scr1.getAvailableSeats());

        System.out.println("\nTrying to add a booking for 10 people for that screening");

        try {
            eliseo.addBooking("Federico",scr1,15);
        } catch (NotEnoughSpaceException | NegativePeopleException | WrongNameException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTrying to add a booking with negative people");

        try {
            eliseo.addBooking("Federico",scr1,-15);
        } catch (NotEnoughSpaceException | NegativePeopleException | WrongNameException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTrying to add a booking with null name");
        try {
            eliseo.addBooking(null,scr1,15);
        } catch (NotEnoughSpaceException | NegativePeopleException | WrongNameException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("How many Seats are Available for "+ f1+" ?");
        System.out.println(CentralMng.getAvailableSeatsForFilm(f1));

        System.out.println("When is the first screening of "+ f1+" ?");
        System.out.println(CentralMng.getFirstScreeningAvailableOfFilm(f1));

        System.out.println("When is the first screening of "+ f1+" for 5 people?");
        System.out.println(CentralMng.getFirstScreeningAvailableOfFilm(f1,5));




    }
}
