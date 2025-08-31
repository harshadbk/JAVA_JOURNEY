import java.util.*;

public class listcollection {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(78);
		list.add(87); // add elements in list
		list.add(18);
		list.add(72);
		list.add(28);
		list.add(71);
		list.add(1, 65);
		System.out.println(list);

		list.set(3, 81);
		System.out.println(list); // update the list

		// get elements in list

		System.out.println(list.get(2));

		// remove by index functions in list

		list.remove(1);
		System.out.println(list);

		// remove by numnber function in list

		list.remove(Integer.valueOf(28));
		System.out.println(list);

		// clear the list in list function
		// list.clear();
		// System.out.println(list);

		// check if element present in list of not

		System.out.println(list.contains(71));

		// accessing all elements in list

		for (int element : list) {
			System.out.println(element);
		}

		for (int i = 0; i < list.size(); i++) {
			System.out.println("the list is " + list.get(i));
		}
		Iterator<Integer> it = list.iterator();
		while (it.hasNext()) {
			System.out.println("next element is " + it.next());
		}

	}
}
