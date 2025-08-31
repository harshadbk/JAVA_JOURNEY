
// import java.util.*;

// public class Main{
//   public static void main (String[] args) {
//     // System.out.println("generics in java ");
//     List <String> list = new ArrayList();     // provide type safety using generics in java
//     list.add("harshad");
//     List anotherlist = new ArrayList();
//     anotherlist.add("khatale");
//     System.out.println(list);
//     System.out.println(anotherlist);

//   }
// }

class box<t> {
    t container;

    public void performSomeTask() {
        if (container instanceof String) {
            System.out.println("the length of string is " + (((String) container).length()));
        } else if (container instanceof Integer) {
            int kl = (Integer) container * (Integer) container;
            System.out.println("the square of this number is " + kl);
        } else {
            System.out.println("nothing");
        }
    }

    public box(t container) {
        this.container = container;
    }

    public t getvalue() {
        return this.container;
    }
}

public class generic {
    public static void main(String[] args) {
        box<Integer> b = new box(90);
        // b.container=987;

        System.out.println(b.getvalue());
        System.out.println(b.container.getClass().getName());
        b.performSomeTask();

        box<String> s = new box("harshad");
        System.out.println(s.getvalue());
        System.out.println(s.container.getClass().getName()); // this provide type safety in java
        s.performSomeTask();

        box<Boolean> o = new box(true);
        System.out.println(o.getvalue());
        System.out.println(o.container.getClass().getName());

    }
}
