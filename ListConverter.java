import java.util.*;
import java.util.stream.Collectors;

public class ListConverter {

    public static List<String> convertToListOfStrings(List<List<String>> listOfLists) {
        return listOfLists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<List<String>> listOfLists = new ArrayList<>();
        listOfLists.add(Arrays.asList("warner", "smith", "finch"));
        listOfLists.add(Arrays.asList("fakhar", "babar"));
        listOfLists.add(Arrays.asList("williamson", "latham", "neesham"));

        List<String> flattenedList = convertToListOfStrings(listOfLists);

        System.out.println("Flattened List of Strings:");
        System.out.println(flattenedList);
    }
}
