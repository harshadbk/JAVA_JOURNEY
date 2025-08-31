import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

class person {
    int age;
    String name;

    person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getage() {
        return age;
    }

    public String getname() {
        return name;
    }

    public String toString() {
        return "name:[ " + name + ", age: " + age + " ]";
    }

}

public class comparator {
    public static void main(String[] args) {

        List<person> l = new ArrayList<>();
        l.add(new person(12, "harshad"));
        l.add(new person(78, "aakruti"));
        l.add(new person(67, "vedant"));

        Comparator<person> sorting2 = (p1, p2) -> p2.getage() - p1.getage();
        Comparator<person> sorting = (p1, p2) -> p2.getname().compareTo(p1.getname());

        System.out.println(l);

        Collections.sort(l, sorting);
        for (person p : l) {
            System.out.println(p);
        }

    }
}