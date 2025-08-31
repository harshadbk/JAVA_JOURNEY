// import java.util.Collection;
// import java.util.function.Predicate;
// import java.util.ArrayList;

// public class Generic_method {

//     public static <T> int countElementsWithProperty(Collection<T> collection, Predicate<T> predicate) {
//         int count = 0;
//         for (T element : collection) {
//             if (predicate.test(element)) {
//                 count++;
//             }
//         }
//         return count;
//     }

//     public static void main(String[] args) {

//         Collection<Integer> numbers = new ArrayList();
//         numbers.add(78);
//         numbers.add(12);
//         numbers.add(31);
//         numbers.add(15);
//         numbers.add(67);
//         numbers.add(90);
//         numbers.add(16);
//         Predicate<Integer> isOdd = n -> n % 2 != 0;

//         int oddCount = countElementsWithProperty(numbers, isOdd);
//         System.out.println("Count of odd integers: " + oddCount);
//     }
// }

import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;

public class Generic_method {
    public static <T> int countElementsWithProperty(Collection<T> collection, Predicate<T> predicate) {
        int count = 0;
        for (T element : collection) {
            if (predicate.test(element)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Collection<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        // Define a predicate to check for odd numbers
        Predicate<Integer> isOdd = n -> n % 2 != 0;

        int oddCount = countElementsWithProperty(numbers, isOdd);
        System.out.println("Count of odd integers: " + oddCount);
    }
}