package home.training;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Car {

	private final int gasLevel;

	private final String color;

	private final List<String> passengers;

	private final List<String> trunkContents;

	//private constructor
		private Car(int gasLevel, String color, List<String> passengers, List<String> trunkContents) {
			super();
			this.gasLevel = gasLevel;
			this.color = color;
			this.passengers = passengers;
			this.trunkContents = trunkContents;
		}
		
		
		//using a named static factory method(=> conveying the meaning of the arguments to it)
		//starting from java8 => exclusive use of static factories instead of having public constructors
		//with the exception of exceptions.
		public static Car withGasColorPassengers(int gasLevel, String color, String... passengers) {
			//using immutable data whenever possible.
			List<String> p = Collections.unmodifiableList(Arrays.asList(passengers));
			
			Car self = new Car(gasLevel, color, p, null);
			return self;
		}
		
		//another static factory 
		public static Car withGasColorPassengersAndTrunk(int gasLevel, String color, String... passengers) {
			//using immutable data whenever possible.
			List<String> p = Collections.unmodifiableList(Arrays.asList(passengers));
			
			Car self = new Car(gasLevel, color, p, 
					Arrays.asList("jack", "wrench", "spare whell"));
			return self;
		}


		
		public int getGasLevel() {
			return gasLevel;
		}


		public String getColor() {
			return color;
		}


		public List<String> getPassengers() {
			return passengers;
		}


		public List<String> getTrunkContents() {
			return trunkContents;
		}


		//for debugging purposes:
		@Override
		public String toString() {
			return "Car [gasLevel=" + gasLevel + ", color=" + color + ", passengers=" + passengers + 
					(trunkContents != null? 
							", trunkContents= " + trunkContents
							: ", trunkContents = ----") + "]";
		}
		
		
		//lambda expression:
		//1- private => client who need this lambda can 
		//   only deal with factory function that is :getRedCarCriterion()
		//2- static => it belong to the class idea similar to MAXIMUM_SPEED(SAME FOR ALL INSTANCES)
		//3- final a behavior is declared and initialized and can' change it's value after that.
		private static final SelectCriteria RED_CAR_CRITERION =  (Car c) -> {
			return c.color.equalsIgnoreCase("red")? true : false;
		};
		
		
		//4- factory function that return lambda variable here but may return any instance of SelectionCritieria instance
		public static SelectCriteria getRedCarCriterion() {
			return RED_CAR_CRITERION; 
		}
		
		
		//step 1: Creating criteria class
		//it's completely legitimate and proper to embed one class inside 
		//another class.
		
		
		//step2: FACTORY
		public static SelectCriteria getGasLevelCriterion(final int threshold) {
			//in this case, this factory can't return a singleton object because
			//each time we call this factory, we could be providing a different threshold.
			//
			return c -> {return c.gasLevel > threshold ? true: false;};  
		}
		
		
}
