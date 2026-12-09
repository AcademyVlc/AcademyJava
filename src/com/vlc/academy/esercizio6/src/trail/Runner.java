package com.vlc.academy.esercizio6.src.trail;

public class Runner {
    private static int serial=1;
    private final String name,surname;
    private final int bibNumber;

    public Runner(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.bibNumber = serial++;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getBibNumber(){
        return bibNumber;
    }


    @Override
    public String toString() {
        return surname + "," + name + "," + bibNumber;
    }
}
