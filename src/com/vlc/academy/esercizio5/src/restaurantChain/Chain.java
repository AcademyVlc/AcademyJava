package com.vlc.academy.esercizio5.src.restaurantChain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Chain {
	List<Restaurant> restaurants = new ArrayList<>();

		public void addRestaurant(String name, int tables) throws InvalidName, WrongInputException {

			checkInput(name, tables);

			Restaurant r=new Restaurant(name,tables);
			restaurants.add(r);
		}

	private static void checkInput(String name, int tables) throws InvalidName, WrongInputException {
		if(name ==null || name.isEmpty()) throw new InvalidName("Name is null or empty");

		if(tables <1) throw new WrongInputException("Illegal number of tables");
	}

	public Restaurant getRestaurant(String name) throws InvalidName{

			Restaurant r= restaurants
					.stream()
					.filter(res->res.getName().equals(name))
					.findFirst().orElse(null);

			if(r==null) throw new InvalidName("Restaurant not found");

			return r;
		}
		
		public List<Restaurant> sortByIncome(){
			return restaurants
					.stream()
					.sorted(Comparator.comparing(Restaurant::getIncome).reversed())
					.toList();

		}
		
		public List<Restaurant> sortByRefused(){
			return restaurants
					.stream()
					.sorted(Comparator.comparing(Restaurant::getRefused))
					.toList();
		}
		
		public List<Restaurant> sortByUnusedTables(){
			return restaurants
					.stream()
					.sorted(Comparator.comparing(Restaurant::getUnusedTables))
					.toList();
		}
}
