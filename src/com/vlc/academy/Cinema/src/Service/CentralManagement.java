package com.vlc.academy.Cinema.src.Service;

import com.vlc.academy.Cinema.src.Exceptions.DuplicateException;
import com.vlc.academy.Cinema.src.Exceptions.FilmDurationException;
import com.vlc.academy.Cinema.src.Exceptions.FilmNotInCatalogueException;
import com.vlc.academy.Cinema.src.Exceptions.WrongNameException;
import com.vlc.academy.Cinema.src.Model.*;

import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

public class CentralManagement {
    private final List<Cinema> cinemas=new ArrayList<>();
    private final List<Film> films=new ArrayList<>();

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

    public List<Cinema> getCinemas() {
        return cinemas;
    }

    public Cinema getCinemaByName(String name) {
        return cinemas
                .stream()
                .filter(cinema -> cinema.getName().equals(name))
                .findFirst().orElse(null);
    }

    public void registerFilm(Film film) throws WrongNameException, FilmDurationException {

        if(film==null || film.getName()==null ||film.getName().isEmpty()) throw new WrongNameException();
        if(film.getDurationInMinutes()<10 || film.getDurationInMinutes()>300) throw new FilmDurationException();
        films.add(film);
    }

    public Film getFilmByName(String filmName){
        return films
                .stream()
                .filter(film->film.getName().equals(filmName))
                .findFirst().orElse(null);
    }

    public void addFilmToCinemaCatalogue(Film film,Cinema cinema) throws WrongNameException, FilmDurationException, FilmNotInCatalogueException {

        if(films.contains(film)) cinema.addToCatalogue(film);
        else throw new FilmNotInCatalogueException();
    }

    public int getAvailableSeatsForFilm(Film film){
        int sum=0;
         for(Cinema c:cinemas){
            sum= c.getScreenings()
                     .stream()
                     .filter(screening -> screening.getFilm().equals(film))
                     .mapToInt(Screening::getAvailableSeats)
                     .sum();
         }
        return sum;
    }

    public Screening getFirstScreeningAvailableOfFilm(Film film){
        Screening res=null;
        for(Cinema c:cinemas){
             res=c.getScreenings()
                    .stream()
                    .filter(screening -> screening.getFilm().equals(film))
                     .filter(screening -> screening.getAvailableSeats()>0)
                    .findFirst().orElse(null);
        }
        return res;

    }

    public Screening getFirstScreeningAvailableOfFilm(Film film,int numOfPeople){
        Screening res=null;
        for(Cinema c:cinemas){
            res=c.getScreenings()
                    .stream()
                    .filter(screening -> screening.getFilm().equals(film))
                    .filter(screening -> screening.getAvailableSeats()>numOfPeople)
                    .findFirst().orElse(null);
        }
        return res;

    }


    public LinkedList<Cinema> getCinemasByEarning(){
        return cinemas
                .stream()
                .sorted(Comparator.comparing(Cinema::getEarnings))
                .collect(Collectors.toCollection(LinkedList::new));

    }


    public Film getBestSeller(){

        return  cinemas.stream()
                .map(Cinema::getFilmsCatalogue)
                .flatMap(Collection::stream)
                .max(Comparator.comparing(Film::getNumOfSales)).orElse(null);

    }


    public String getBestSellerString(){
        Film bestFilm=
                cinemas.stream()
                        .map(Cinema::getFilmsCatalogue)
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

    public List<Cinema> allCinemasWithThisFilmScreening(String filmName){

        //TODO
        return cinemas
                .stream()
                .filter(cinema -> cinema.isThisFilmInCatalogue(filmName))
                .toList();

    }

}
