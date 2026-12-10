package com.vlc.academy.esercizio7.src.applications;

import java.util.List;

public class Applicant {
    private final String name;
    private final List<Capability> capabilities;
    private boolean applied;
    private Position position;

    public Applicant(String name, List<Capability> capabilities) {
        this.name = name;
        this.capabilities = capabilities;
        this.applied = false;
    }

    public String getName() {
        return name;
    }

    public List<Capability> getCapabilities() {
        return capabilities;
    }

    public boolean hasApplied() {
        return applied;
    }

    public void apply(Position position) {
        applied = true;
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }
}
