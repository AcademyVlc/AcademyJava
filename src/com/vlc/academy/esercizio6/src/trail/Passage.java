package com.vlc.academy.esercizio6.src.trail;

public class Passage {
    private final Delegate delegate;
    private final Location location;
    private final Runner runner;
    private final long time;

    public Passage(Delegate delegate, Location location, Runner runner,long time) {
        this.delegate = delegate;
        this.location = location;
        this.runner = runner;
        this.time = time;
    }

    public Delegate getDelegate() {
        return delegate;
    }

    public Location getLocation() {
        return location;
    }

    public Runner getRunner() {
        return runner;
    }

    public long getTime() {
        return time;
    }
}
