package FirstProject;

import java.util.Queue;
import java.util.LinkedList;

public class QueueExample {
    public static void main(String[] args) {

        Queue<String> q = new LinkedList<>();

        // Add elements
        q.add("Apple");
        q.add("Banana");
        q.add("Orange");

        System.out.println("Queue: " + q);

        // Remove element
        q.poll();

        System.out.println("After Remove: " + q);

        // Display front element
        System.out.println("Front: " + q.peek());
    }
}
