package FirstProject;
import java.util.HashMap;
import java.util.Map;
public class MapExample {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Orange");
        System.out.println("Map: " + map);
        System.out.println("Value: " + map.get(2));
        map.put(2, "Mango");
        System.out.println("After Update: " + map);
        map.remove(3);
        System.out.println("After Remove: " + map);
    }
}
