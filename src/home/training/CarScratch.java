package home.training;

import java.time.LocalDate;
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
		
		
		/*
		 * List<Car> redCars = selectByCriterion(cars, Car.getRedCarCriterion());
		 * showAll(redCars);
		 */
		
		System.out.println("Show cars with gas levels greater than or equal to 6");
		showAll(selectByCriterion(cars, Car.getGasLevelCriterion(6)));
		
		
		//working with Strings:
		List<String> colors = Arrays.asList("LightCoral", "pink", "Blue", "Orange", "Gold", "pulm", "limeGreen");
		showAll(selectByCriterion(colors, (c)-> {return c.length() > 5;} ) );
		showAll(selectByCriterion(colors, (clr)-> {return Character.isUpperCase(clr.charAt(0));}));
		
		//working with LocalDates:
		LocalDate today = LocalDate.now();
		List<LocalDate> dates = Arrays.asList(today, today.plusDays(1), today.plusDays(7), today.minusDays(1) );
		List<LocalDate> futureDates = selectByCriterion(dates, dt -> {return dt.isAfter(today); });
		
		showAll(futureDates);
		
		
	}
	
	//utility method:
	public static <E> void showAll (List<E> list) {
		int counter = 1;
		for (E e : list) {
			System.out.println(counter + "- " + e);
			counter ++;
		}
		System.out.println("----------------------------------------------");
	}
	
	//method that receives a method that hold a behavior to perform its logic:
	public static <T> List<T> selectByCriterion (List<T> list, SelectCriteria<T> crit) {
		List<T> selectedCars = new ArrayList<T>();
		
		for (T x : list) {
		  if (crit.test(x)) {
			 selectedCars.add(x);
		  }
		}
		return selectedCars;
	}
	
	
	
}
