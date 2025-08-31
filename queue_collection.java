
import java.util.LinkedList;
import java.util.Queue;

public class queue_collection {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        // Add elements to the queue
        queue.offer("Alice");
        queue.offer("Bob");
        queue.offer("Charlie");

        // Retrieve and remove the head of the queue
        String head1 = queue.poll();
        String head2 = queue.poll();

        System.out.println("Head 1: " + head1); // Head 1: Alice
        System.out.println("Head 2: " + head2); // Head 2: Bob

        // Retrieve but do not remove the head of the queue
        String peek = queue.peek();

        System.out.println("Peek: " + peek); // Peek: Charlie

        // Size of the queue
        int size = queue.size();
        System.out.println("Size: " + size); // Size: 1
    }
}
