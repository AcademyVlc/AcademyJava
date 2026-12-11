package com.vlc.academy.Cinema.src.Exceptions;

public class FilmNotInCatalogueException extends Exception {

    public FilmNotInCatalogueException(String message) {
        super(message);
    }

    public FilmNotInCatalogueException() {
        super("Film not in catalogue");
    }


}
