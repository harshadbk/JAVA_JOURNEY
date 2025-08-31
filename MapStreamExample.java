import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class MapStreamExample {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");

        // Convert the list to a Stream
        Stream<String> fruitStream = fruits.stream();

        // Use the map method to transform elements
        Stream<String> upperCaseFruits = fruitStream.map(fruit -> fruit.toUpperCase());

        // Now, you can perform operations on the mapped Stream
        upperCaseFruits.forEach(System.out::println);
    }
}
