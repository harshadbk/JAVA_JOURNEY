import java.util.SortedSet;
import java.util.TreeSet;

public class sorted_set {
    public static void main(String[] args) {
        // Create a TreeSet of integers
        SortedSet<Integer> sortedSet = new TreeSet<>();

        // Add elements to the sorted set
        sortedSet.add(5);
        sortedSet.add(2);
        sortedSet.add(8);
        sortedSet.add(1);
        sortedSet.add(89);
        sortedSet.add(3);
        sortedSet.add(45);

        System.out.println("Sorted Set: " + sortedSet); // Sorted Set: [1, 2, 5, 8]

        // Get the first and last elements
        int first = sortedSet.first();
        int last = sortedSet.last();

        System.out.println("First element: " + first); // First element: 1
        System.out.println("Last element: " + last); // Last element: 8
    }
}
