import java.util.ArrayList;
import java.util.Collection;

public class COLLECTION_INTERFACE {
    public static void main(String[] args) {

        Collection<String> names = new ArrayList<>();
        Collection<String> names2 = new ArrayList<>();

        names2.add("buttler");
        names2.add("markram");
        names2.add("dhoni");
        names2.add("russel");

        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("buttler");

        names.addAll(names2);
        System.out.println(names);

        boolean b = names.containsAll(names2);
        System.out.println(b);

        names2.retainAll(names);
        System.out.println(names2);
        names.removeAll(names2);
        System.out.println(names);

        System.out.println("Collection: " + names);

        boolean isEmpty = names.isEmpty();
        System.out.println("Is the collection empty? " + isEmpty);

        int size = names.size();
        System.out.println("Size of the collection: " + size);

        boolean containsCharlie = names.contains("Charlie");
        System.out.println("Does the collection contain Charlie? " + containsCharlie);

        names.remove("Bob");
        System.out.println("After removing Bob: " + names);

        names.clear();
        System.out.println("After clearing the collection: " + names);

    }
}
