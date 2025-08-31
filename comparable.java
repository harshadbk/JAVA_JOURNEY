import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

class person implements Comparable<person> {

    int age;
    String name;

    @Override
    // public int compareTo(person p){
    // return p.age-this.age;
    // }

    public int compareTo(person p) {
        return this.name.compareTo(p.name);
    }

    person(int age, String name) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }

}

public class comparable {
    public static void main(String[] args) {

        List<person> l = new ArrayList<>();
        l.add(new person(23, "hardik"));
        l.add(new person(45, "rohit"));
        l.add(new person(12, "rahane"));

        System.out.println(l);
        Collections.sort(l);
        for (person p : l) {
            System.out.println(p);
        }

    }
}