package com.vlc.academy.esercizio6.src.trail;

import java.io.Serial;

public class TrailException extends Exception {
    @Serial
    private static final long serialVersionUID = 1L;
    
    public TrailException(){
        super("Trail error");
    }
    
    public TrailException(String msg){
        super(msg);
    }

}
