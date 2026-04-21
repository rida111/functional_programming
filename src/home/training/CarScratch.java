package home.training;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class CarScratch {

	
	public static void main(String[] args) {

		//list of cars:
		List<Car> cars = Arrays.asList(
				Car.withGasColorPassengers(6, "Red", "Fred", "Jim", "Sheila"),
				Car.withGasColorPassengers(3, "Octarine", "Rincewind", "Ridcully"),
				Car.withGasColorPassengers(9, "Black", "Weatherwax", "Margrat"),
				Car.withGasColorPassengers(7, "Green", "Valentine", "Gillian", "Anne", "Dr. Mahmoud"),
				Car.withGasColorPassengers(6, "Red", "Ender", "Hyrum", "Bonzo"));
		
		
		List<Car> redCars = selectByCriterion(cars, Car.getRedCarCriterion());
		showAll(redCars);
	}
	
	//utility method:
	public static void showAll (List<Car> cars) {
		int counter = 1;
		for (Car car : cars) {
			System.out.println(counter + "- " + car);
			counter ++;
		}
		System.out.println("----------------------------------------------");
	}
	
	//utility method:
	public static List<Car> selectByCriterion (List<Car> cars, SelectCriteria crit) {
		List<Car> selectedCars = new ArrayList<Car>();
		
		for (Car car : cars) {
		  if (crit.test(car)) {
			 selectedCars.add(car);
		  }
		}
		return selectedCars;
	}
	
	//utility show red cars:
	//creating a new list is functional way. Suppose it filters the same list and other pieces of our code uses that list
	//=> they will notice that blue cars and other than red have disappeared from the list.
	public static List<Car> getRedCars(List<Car> in) {
		List<Car> out = new ArrayList<Car>();
		
		for(Car c: in) {
			if(c.getColor().equalsIgnoreCase("red")) {
				out.add(c);
			}
		}
		return out;
	}
	
}
