import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class set_collection {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("Alice");
        set.add("Bob");
        set.add("bennet");
        set.add("roy");

        set.add("guptill");
        System.out.println(set);

        boolean removed = set.remove("Bob");
        System.out.println(removed);

        boolean contains = set.contains("Bob");
        System.out.println(contains);

        int size = set.size();
        System.out.println(size);

        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            String element = iterator.next();
            System.out.println("Element: " + element);
        }
    }
}
