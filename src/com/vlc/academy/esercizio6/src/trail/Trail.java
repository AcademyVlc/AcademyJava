package com.vlc.academy.esercizio6.src.trail;

import java.util.*;

public class Trail {
    private final List<Runner> runners = new ArrayList<>();
    private final List<Location> locations = new LinkedList<>();
    private final List<Delegate> delegates = new ArrayList<>();
    private final Map<Location, List<Delegate>> locationDelegates = new HashMap<>();
    private final List<Passage> passages = new ArrayList<>();

    public int newRunner(String name, String surname) {

        if (name.isEmpty() || surname.isEmpty() || name == null || surname == null) {
            throw new RuntimeException("Wrong input");
        }

        Runner r = new Runner(name, surname);
        runners.add(r);
        return r.getBibNumber();
    }

    public Runner getRunner(int bibNumber) throws TrailException {
        Runner r = runners
                .stream()
                .filter(run -> run.getBibNumber() == bibNumber)
                .findFirst().orElse(null);

        if (r == null) {
            throw new TrailException("Runner not found");
        }
        return r;
    }

    public Collection<Runner> getRunner(String surname) {
        return
                runners
                        .stream()
                        .filter(r -> r.getSurname().equals(surname))
                        .sorted(Comparator.comparingInt(Runner::getBibNumber))
                        .toList();
    }

    public List<Runner> getRunners() {
        return runners
                .stream()
                .sorted(Comparator.comparingInt(Runner::getBibNumber))
                .toList();
    }

    public List<Runner> getRunnersByName() {
        return runners
                .stream()
                .sorted(Comparator
                        .comparing(Runner::getSurname)
                        .thenComparing(Runner::getName)
                        .thenComparing(Runner::getBibNumber))
                .toList();
    }

    public void addLocation(String location) {
        if (location.isEmpty() || location == null) {
            throw new RuntimeException("Wrong input");
        }
        Location l = new Location(location);
        locations.add(l);
        locationDelegates.put(l, new ArrayList<Delegate>());

    }

    public Location getLocation(String location) {
        return locations
                .stream()
                .filter(l -> l.getName().equals(location))
                .findFirst().orElse(null);
    }

    public List<Location> getPath() {
        return locations;
    }

    public void newDelegate(String name, String surname, String id) {
        if (name.isEmpty() || surname.isEmpty() || id.isEmpty() || name == null || surname == null || id == null) {
            throw new RuntimeException("Wrong input");
        }

        Delegate d = new Delegate(name, surname, id);
        delegates.add(d);
    }

    public List<String> getDelegates() {
        return delegates
                .stream()
                .sorted(Comparator
                        .comparing(Delegate::getSurname)
                        .thenComparing(Delegate::getName))
                .map(Delegate::toString)
                .toList();
    }


    public void assignDelegate(String location, String delegate) throws TrailException {

        Location loc = getLocationFromName(location);
        Delegate del = getDelegateFromId(delegate);
        if (del == null || loc == null) {
            throw new TrailException("Delegate or location not found");
        }

        locationDelegates.get(loc).add(del);

    }

    private Location getLocationFromName(String name) {
        return locations.stream().filter(l -> l.getName().equals(name)).findFirst().orElse(null);
    }

    private Delegate getDelegateFromId(String id) {
        return delegates.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }

    public List<String> getDelegates(String location) {

        return locationDelegates
                .get(getLocationFromName(location))
                .stream()
                .sorted(Comparator
                        .comparing(Delegate::getSurname)
                        .thenComparing(Delegate::getName))
                .map(Delegate::toString)
                .toList();
    }

    public long recordPassage(String delegate, String location, int bibNumber) throws TrailException {
        Delegate d = getDelegateFromId(delegate);
        Location l = getLocationFromName(location);
        Runner r = getRunner(bibNumber);
        long time = System.currentTimeMillis();

        if (d == null || l == null || r == null) {
            throw new TrailException("Wrong input");
        }

        passages.add(new Passage(d, l, r, time));

        return time;
    }

    public long getPassTime(String position, int bibNumber) throws TrailException {

        Location l = getLocationFromName(position);
        Runner r = getRunner(bibNumber);

        if (l == null || r == null) {
            throw new TrailException("Wrong location or runner");
        }

        Passage pass =
                passages
                        .stream()
                        .filter(p -> p.getLocation().equals(l))
                        .filter(p -> p.getRunner().equals(r))
                        .findFirst().orElse(null);

        if (pass == null) return -1;
        return pass.getTime();
    }

    public List<Runner> getRanking(String location) {
        Location l = getLocationFromName(location);
        return passages
                .stream()
                .filter(p -> p.getLocation().equals(l))
                .sorted(Comparator.comparing(Passage::getTime))
                .map(Passage::getRunner)
                .toList();
    }

    public List<Runner> getRanking() {
        return passages.stream()
                .sorted(Comparator.comparing((Passage pas) -> pas.getLocation().getOrderNum()).reversed()
                .thenComparing(Passage::getTime))
                .map(Passage::getRunner)
                .toList();

    }
}
