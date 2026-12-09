package com.vlc.academy.esercizio5.src.restaurantChain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Restaurant {
	private final static int SEATS_AT_TABLE=4;
	private final String name;
	private final int tables;
	private int reservedTables;
	private final List<Menu> menus = new ArrayList<>();
	private final List<Reservation> reservations = new ArrayList<>();
	private final List<Reservation> refusedReservations = new ArrayList<>();
	private double income;

    public Restaurant(String name, int tables) {
        this.name = name;
        this.tables = tables;
		this.reservedTables = 0;
		this.income=0.0;
    }

    public String getName() {
        return name;
    }

    public int getTables() {
        return tables;
    }


    public void addMenu(String name, double price) throws InvalidName{
		if(menuExists(name)){
			throw new InvalidName("Menu name already exists!");
		}

		Menu m=new Menu(name, price);
		menus.add(m);
	}

	public boolean menuExists(String name){
		return menus.stream().anyMatch(m->m.getName().equals(name));
	}
	
	public int reserve(String name, int persons) throws InvalidName{

		if(reservationExists(name)){
			throw new InvalidName("Reservation representative name already exists!");
		}

		Reservation r=new Reservation(name, persons,this);

		int availableSeats=getUnusedTables()*SEATS_AT_TABLE;
		//There is not enough space
		if(availableSeats<persons){
			refusedReservations.add(r);
			return 0;
		}else
		//There is enough space
		{
		reservations.add(r);
		int usedTables= (int) Math.ceil((double) persons / SEATS_AT_TABLE);
		reservedTables+=usedTables;
		return usedTables;

		}


	}


	public boolean reservationExists(String name){
		return reservations.stream().anyMatch(r->r.getRepresentativeName().equals(name));
	}
	
	public int getRefused(){
		return refusedReservations
                .stream()
                .map(Reservation::getCustomersNumber)
				.mapToInt(Integer::intValue)
				.sum();
	}
	
	public int getUnusedTables(){
		return tables-reservedTables;
	}

	public Reservation getReservationFromName(String name){
		return reservations
				.stream()
				.filter(r->r.getRepresentativeName().equals(name))
				.findFirst().orElse(null);
	}
	
	public boolean order(String name, String... menu) throws InvalidName{
		if(!menuCheck(menu)){
			throw new InvalidName("There is an invalid menu");
		}

		Reservation r=getReservationFromName(name);
		if(r==null){throw new InvalidName("Reservation does not exist!");}

		//ordine accettato
		if(menu.length>=r.getCustomersNumber()){
			r.setAnOrder(getOrderedMenus(menu));
			return true;
		}
		//ordine rifiutato
		else{
			return false;
		}
	}

    private List<Menu> getOrderedMenus(String[] menu) {
		List<Menu> tmp=new ArrayList<>();
		for (String s : menu) {
					menus
					.stream()
					.filter(m->m.getName().equals(s))
					.forEach(tmp::add);
		}
		return tmp;

    }

    //Returns true if all the menu in the array are present
    private boolean menuCheck(String[] menu) {
        for (String s : menu) {
            if (menus
                    .stream()
                    .noneMatch(m -> m.getName().equals(s))) return false;
        }
		return true;
    }

    public List<String> getUnordered(){
		return reservations.stream()
				.filter(r -> !r.hasOrdered())
				.map(Reservation::getRepresentativeName)
				.sorted(String::compareTo)
				.collect(Collectors.toList());
	}
	
	public double pay(String name) throws InvalidName{
		Reservation r=getReservationFromName(name);
		if(r==null){ throw new InvalidName(name + "has not reserved any table");}

		r.payForAllOrderedMenus();
		return r.getTotalMenusPrice();
	}
	
	public List<String> getUnpaid(){
		return reservations
				.stream()
				.filter(r->!r.isPayed())
				.filter(Reservation::hasOrdered)
				.map(Reservation::getRepresentativeName)
				.sorted(String::compareTo)
				.collect(Collectors.toList());
	}

	public void updateIncome(double payment){
		income+=payment;
	}
	
	public double getIncome(){
		return income;
	}

}
