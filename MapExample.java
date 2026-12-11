package FirstProject;

import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        // Add elements
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Orange");

        // Display
        System.out.println("Map: " + map);

        // Access element
        System.out.println("Value: " + map.get(2));

        // Update element
        map.put(2, "Mango");

        System.out.println("After Update: " + map);

        // Remove element
        map.remove(3);

        System.out.println("After Remove: " + map);
    }
}