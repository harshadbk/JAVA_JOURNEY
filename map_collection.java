import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.Collection;

public class map_collection {
    public static void main(String[] args) {
        // Create a Map with String keys and Integer values
        Map<String, Integer> map = new HashMap<>();

        // Adding key-value pairs to the map
        map.put("Alice", 30);
        map.put("Bob", 25);
        map.put("Charlie", 35);

        // 1. Basic Operations
        int size = map.size();
        boolean isEmpty = map.isEmpty();
        boolean containsKey = map.containsKey("David");
        boolean containsValue = map.containsValue(30);

        System.out.println("Size: " + size); // Size: 3
        System.out.println("Is Empty: " + isEmpty); // Is Empty: false
        System.out.println("Contains David? " + containsKey); // Contains David? false
        System.out.println("Contains 30? " + containsValue); // Contains 30? true

        // 2. Accessing Values
        int age = map.get("Bob");
        System.out.println("Bob's Age: " + age); // Bob's Age: 25

        // 3. Removing Entries
        int removedAge = map.remove("Charlie");
        System.out.println("Removed Charlie's Age: " + removedAge); // Removed Charlie's Age: 35

        // 4. Bulk Operations
        Map<String, Integer> anotherMap = new HashMap<>();
        anotherMap.put("David", 40);
        anotherMap.put("Eve", 28);

        map.putAll(anotherMap);
        System.out.println("Merged Map: " + map); // Merged Map: {Alice=30, Bob=25, David=40, Eve=28}

        // 5. Key Set, Values, and Entry Set Views
        Set<String> keys = map.keySet();
        Collection<Integer> values = map.values();
        Set<Map.Entry<String, Integer>> entries = map.entrySet();

        System.out.println("Keys: " + keys); // Keys: [Alice, Bob, David, Eve]
        System.out.println("Values: " + values); // Values: [30, 25, 40, 28]
        System.out.println("Entries: " + entries); // Entries: [Alice=30, Bob=25, David=40, Eve=28]

        // 6. Entry Operations
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String name = entry.getKey();
            int personAge = entry.getValue();
            System.out.println(name + "'s Age: " + personAge);
        }
    }
}
