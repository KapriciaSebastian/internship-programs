package FirstProject;
import java.util.*;
import java.util.LinkedList;
 class SetExample {
	public static void main(String[] args) {
		Set fruits = new HashSet<>();

		        // Add elements
		        fruits.add("Apple");
		        fruits.add("Mango");
		        fruits.add("Orange");
		        fruits.add("Apple");

		        // Display elements
		        System.out.println("Fruits: " + fruits);

		        // Remove element
		        ((HashSet) fruits).remove("Mango");

		        // Check element
		        System.out.println("Contains Apple: " + fruits.contains("Apple"));

		        // Display size
		        System.out.println("Size: " + fruits.size());

		        // Display after removal
		        System.out.println("After Remove: " + fruits);
		    }
}


