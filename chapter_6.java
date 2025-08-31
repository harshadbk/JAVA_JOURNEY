import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class person implements Comparable<person> {
    public int age;
    public String name;

    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int compareTo(person otherperson) {
        return Integer.compare(this.age, otherperson.age);
    }

    public String toString() {
        return "name: " + name + " age: " + age; // Added a space after "name:" and before "age:"
    }
}

public class chapter_6 {
    public static void main(String[] args) {
        List<person> l1 = new ArrayList<>();
        l1.add(new person("harshad", 16));
        l1.add(new person("pant", 25));
        l1.add(new person("surya", 31));
        l1.add(new person("hardik", 33));

        Collections.sort(l1);

        for (person p : l1) {
            System.out.println(p);
        }
    }
}
