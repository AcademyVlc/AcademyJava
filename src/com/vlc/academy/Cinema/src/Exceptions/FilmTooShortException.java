package com.vlc.academy.Cinema.src.Exceptions;

public class FilmTooShortException extends Exception {

    public FilmTooShortException(String message) {
        super(message);
    }

    public FilmTooShortException() {
        super("Film must be at least 10 minutes long");
    }
}
