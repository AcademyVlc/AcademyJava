package com.vlc.academy.Cinema.src.Exceptions;

public class WrongNameException extends Exception {
    public WrongNameException(String message) {
        super(message);
    }

    public WrongNameException() {
        super("You inserted an invalid name");
    }


}
