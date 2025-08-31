import java.util.Arrays;
import java.util.List;

public class stream_foreach {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");

        // Convert the list to a Stream
        fruits.stream()
                .forEach(fruit -> System.out.println("Processing: " + fruit));

        // You can also use method references in forEach
        fruits.stream()
                .forEach(System.out::println);
    }
}
