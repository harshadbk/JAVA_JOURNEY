import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class stream_api {
    public static void main(String[] args) {

        List<Integer> l = List.of(56, 35, 84, 87, 62, 53, 76, 52, 32); // immutable list

        System.out.println(l);
        for (Integer i : l) {
            System.out.println(i);
        }

        System.out.println(l.contains(76));

        List<Integer> l1 = Arrays.asList(76, 87, 53, 75, 45, 36, 52, 57, 64, 98, 68, 47, 78); // immutable list

        System.out.println(l1);

        Stream<Integer> stream = l.stream();

        List<Integer> newlist = stream.filter(i -> i % 2 == 0).collect(Collectors.toList());
        System.out.println(newlist);

        // another method for implimenting stream api

        System.out.println(l1);
        List<Integer> another_list = l1.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
        System.out.println(another_list);

        List<Integer> newlist2 = l1.stream().filter(i -> i > 100).collect(Collectors.toList());
        System.out.println(newlist2);

    }
}