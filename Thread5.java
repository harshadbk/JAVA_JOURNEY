import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

public class Thread5 {
    public static void main(String[] args) {
        List<Integer> l1 = Arrays.asList(1, 2, 3, 4, 5, 6);
        l1.stream().parallel().forEach(System.out::println);
        System.out.println("\n\n");
        l1.parallelStream().forEach(x -> System.out.println(x));
    }
}