package com.vlc.academy.Cinema.src.Service;

import com.vlc.academy.Cinema.src.Exceptions.DuplicateException;
import com.vlc.academy.Cinema.src.Exceptions.WrongNameException;
import com.vlc.academy.Cinema.src.Model.*;

import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

public class CentralManagement {
    private final List<Cinema> cinemas=new ArrayList<>();

    public void addCinema(String name, LocalTime openingTime, LocalTime closureTime) throws WrongNameException, DuplicateException {
        if(name==null || name.isEmpty()) throw new WrongNameException();
        if(getCinemaByName(name)!= null) throw new DuplicateException("Duplicate Cinema");

        cinemas.add(new Cinema(name,openingTime,closureTime));
    }

    //If I don't give opening/closure time there is a default 12:00-23:59
    public void addCinema(String name) throws WrongNameException, DuplicateException {
        if(name==null || name.isEmpty()) throw new WrongNameException();
        if(getCinemaByName(name)!= null) throw new DuplicateException("Duplicate Cinema");

        cinemas.add(new Cinema(name));
    }

    private Cinema getCinemaByName(String name) {
        return cinemas
                .stream()
                .filter(cinema -> cinema.getName().equals(name))
                .findFirst().orElse(null);
    }

    public LinkedList<Cinema> getCinemasByEarning(){
        return cinemas
                .stream()
                .sorted(Comparator.comparing(Cinema::getEarnings))
                .collect(Collectors.toCollection(LinkedList::new));

    }


    public Film getBestSeller(){

        return  cinemas.stream()
                .map(Cinema::getFilms)
                .flatMap(Collection::stream)
                .max(Comparator.comparing(Film::getNumOfSales)).orElse(null);

    }


    public String getBestSellerString(){
        Film bestFilm=
                cinemas.stream()
                        .map(Cinema::getFilms)
                        .flatMap(Collection::stream)
                        .max(Comparator.comparing(Film::getNumOfSales)).orElse(null);

        String s="No films";
        if(bestFilm!=null) s=("The Best Seller is ") +bestFilm.getName() +" " + bestFilm.getNumOfSales()+ " sales" ;

        return s;
    }


    public String getCinemasByNumOfBookings(){
         LinkedList<Cinema> orderedCinemas=cinemas
                 .stream()
                 .sorted(Comparator.comparing(cinema -> cinema.getBookings().size()))
                 .collect(Collectors.toCollection(LinkedList::new));

         StringBuilder resultString= new StringBuilder();
         for(Cinema c:orderedCinemas){
             StringFormatter(c, resultString);
         }

         return resultString.toString();

    }

    private static void StringFormatter(Cinema c, StringBuilder resultString) {
        resultString.append(c.toString());
        resultString.append(" bookings:");
        resultString.append(c.getBookings().size());
        resultString.append("\n");
    }

    public List<Cinema> allCinemasWithThisFilm(String filmName){
        return cinemas
                .stream()
                .filter(cinema -> cinema.getFilm(filmName)!=null)
                .toList();
    }

}
