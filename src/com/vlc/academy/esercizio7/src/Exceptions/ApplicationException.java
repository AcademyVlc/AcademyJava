package com.vlc.academy.esercizio7.src.Exceptions;

public class ApplicationException extends Exception {
    public ApplicationException(){
        super("ApplicationException");
    }

    public ApplicationException(String msg){
        super(msg);
    }
}
