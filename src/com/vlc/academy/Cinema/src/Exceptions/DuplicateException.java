package com.vlc.academy.Cinema.src.Exceptions;

public class DuplicateException extends Exception {

    public DuplicateException(String message) {
        super(message);
    }

    public DuplicateException() {
        super("There is a duplicate");
    }

}
