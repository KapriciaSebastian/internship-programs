package FirstProject;
import java.util.Queue;
import java.util.LinkedList;
public class QueueExample {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();
        q.add("Apple");
        q.add("Banana");
        q.add("Orange");
        System.out.println("Queue: " + q);
        q.poll();
        System.out.println("After Remove: " + q);
        System.out.println("Front: " + q.peek());
    }
}
