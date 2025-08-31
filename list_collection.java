import java.util.List;
import java.util.ArrayList;

public class list_collection {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("hardik");
        list.add("pant");
        list.add("hazlewood");
        list.add("stark");

        String element = list.get(1); // Retrieves the element at index 1 (pant)
        System.out.println("Element at index 1: " + element);

        list.add(1, "maxwell"); // Inserts "maxwell" at index 1
        System.out.println("Updated List: " + list);

        int index = list.indexOf("hazlewood"); // Retrieves the index of "hazlewood"
        System.out.println("Index of 'hazlewood': " + index);

        int index2 = list.lastIndexOf("stark"); // Retrieves the index of the last occurrence of "stark" (3)
        System.out.println("Last Index of 'stark': " + index2);

        String removedElement = list.remove(3); // Removes and returns element at index 1
        System.out.println("Removed Element: " + removedElement);
        System.out.println("Updated List: " + list);

        List<String> subList = list.subList(1, 3); // Creates a sublist from index 1 (inclusive) to 3 (exclusive)
        System.out.println("Sublist: " + subList);
    }

}
