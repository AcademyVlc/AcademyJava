package com.vlc.academy.Cinema.src.Exceptions;

public class FilmDurationException extends Exception {

    public FilmDurationException(String message) {
        super(message);
    }

    public FilmDurationException() {
        super("Film must be between 10 minutes and 300 minutes long");
    }
}
