package sem4;

import java.util.Arrays;
import java.util.List;

public class parallelstream {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        numbers.stream().parallel().forEach(num -> System.out.println(num));
        System.out.println("\n\n");
        numbers.parallelStream().forEach(num -> System.out.println(num));
    }
}
