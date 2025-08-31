import java.util.stream.Stream;
import java.util.Optional;

public class stream_reduce {
    public static void main(String[] args) {
        Stream<Integer> numbers = Stream.of(1, 5);

        // Use the reduce method to sum the elements in the Stream
        Optional<Integer> sum = numbers.reduce((x, y) -> x + y);

        // Check if the result is present and get the sum
        if (sum.isPresent()) {
            System.out.println("Sum of numbers: " + sum.get());
        } else {
            System.out.println("The Stream was empty.");
        }
    }
}
