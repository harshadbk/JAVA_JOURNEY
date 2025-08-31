import java.util.NavigableSet;
import java.util.TreeSet;

public class navigable_set {
    public static void main(String[] args) {
        // Create a NavigableSet of integers
        NavigableSet<Integer> navigableSet = new TreeSet<>();

        // Add elements to the navigable set
        navigableSet.add(5);
        navigableSet.add(2);
        navigableSet.add(8);
        navigableSet.add(1);

        System.out.println("Navigable Set: " + navigableSet); // Navigable Set: [1, 2, 5, 8]

        // Get the closest elements using NavigableSet methods
        int lower = navigableSet.lower(3); // Greatest element strictly less than 3
        int floor = navigableSet.floor(3); // Greatest element less than or equal to 3
        int ceiling = navigableSet.ceiling(3); // Least element greater than or equal to 3
        int higher = navigableSet.higher(3); // Least element strictly greater than 3

        System.out.println("Lower(3): " + lower); // Lower(3): 2
        System.out.println("Floor(3): " + floor); // Floor(3): 2
        System.out.println("Ceiling(3): " + ceiling); // Ceiling(3): 5
        System.out.println("Higher(3): " + higher); // Higher(3): 5

        // Get a range view of the set
        NavigableSet<Integer> subSet = navigableSet.subSet(2, true, 8, false); // Range from 2 (inclusive) to 8
                                                                               // (exclusive)
        System.out.println("SubSet(2, true, 8, false): " + subSet); // SubSet(2, true, 8, false): [2, 5]
    }
}
