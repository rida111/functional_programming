package home.training;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class PassengerCountOrder implements Comparator<Car> {

	@Override
	public int compare(Car c1, Car c2) {
		return c1.getPassengers().size() - c2.getPassengers().size();
	}
}

public class CarScratch {

	
	public static void main(String[] args) {

		//list of cars:
		List<Car> cars = Arrays.asList(
				Car.withGasColorPassengers(6, "Red", "Fred", "Jim", "Sheila"),
				Car.withGasColorPassengers(3, "Octarine", "Rincewind", "Ridcully"),
				Car.withGasColorPassengers(9, "Black", "Weatherwax", "Margrat"),
				Car.withGasColorPassengers(7, "Green", "Valentine", "Gillian", "Anne", "Dr. Mahmoud"),
				Car.withGasColorPassengers(6, "Red", "Ender", "Hyrum", "Bonzo"));
		
		
	//	showAll(cars); milestone
		
		//now show only red cars:
	//	showAll(getRedCars(cars));  milestone
		
		//sort cars according to passengersCount:
		System.out.println("Sorting cars according to passengers count: ");
		//by sorting we are passing an object holding behavior (and with no state) to perform sorting on that 
		//object which is the list.
		cars.sort(new PassengerCountOrder());
		showAll(cars);
		
		//what if we want to find cars by gas level 
	}
	
	//utility method:
	public static void showAll(List<Car> cars) {
		int counter = 1;
		for (Car car : cars) {
			System.out.println(counter + "- " + car);
			counter ++;
		}
		System.out.println("----------------------------------------------");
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
