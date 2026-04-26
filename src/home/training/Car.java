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
		//starting from java8 => exclusive use of static factories isntead of having public constructors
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
		
		
		//static applies same concept for a static field:
		//(like MAXIMUX_SEED: a field that belongs to the class not instance of it.)
		//private because the factory is returning an instance of an interface. It's not admitting to the actual
		//concrete implementation of that interface => no body can see our class any longer.
		//it turns out that java allows us to make the class itself private
		//step1:
		private static class RedCarCriterion implements SelectCriteria {

			@Override
			public boolean test(Car c) {
				return c.color.equalsIgnoreCase("red")? true : false;
			}
		}
		
		//step2: only one object is needed
		private static final RedCarCriterion RED_CAR_CRITERION = new RedCarCriterion();
		
		//step3: factory method: we can return a type that is assignment compatible 
		//with the return type 
		public static SelectCriteria getRedCarCriterion() {
			return RED_CAR_CRITERION; //recommended way because we can comment this and return new instance of 
			//RedCarCriterion class without the code using it being modified.
		}
		
		
		//step 1: Creating criteria class
		//it's completely legitimate and proper to embed one class inside 
		//another class.
		private static class GasLevelCriterion implements SelectCriteria {

			private int threshold;
			
			public GasLevelCriterion(int threshold) {
				this.threshold = threshold;
			}
			@Override
			public boolean test(Car c) {
				return (c.gasLevel >= threshold ? true : false);
			}
		}
		
		//step2: FACTORY
		public static SelectCriteria getGasLevelCriterion(int gasLevel) {
			//in this case, this factory can't return a singleton object because
			//each time we call this factory, we could be providing a different threshold.
			//
			return new GasLevelCriterion(gasLevel);
		}
		
		
}
