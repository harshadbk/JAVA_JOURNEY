import java.util.Set;
import java.util.HashSet;

class pen {
    int price;
    String color;

    pen(int price, String color) {
        this.price = price;
        this.color = color;
    }

    @Override
    public boolean equals(Object obj) {
        // casting
        pen is = (pen) obj;
        boolean isEqual = this.price == is.price && is.color.equals(is.color);
        return isEqual;
    }

    @Override
    public int hashCode() {
        return price + color.hashCode();
    }

}

public class hashcode {
    public static void main(String[] args) {
        pen p = new pen(12, "red");
        pen p2 = new pen(12, "red");

        System.out.println(p);
        System.out.println(p2);

        System.out.println(p.equals(p2));
        Set<pen> s = new HashSet<>();
        s.add(p);
        s.add(p2);
        System.out.println(s);

    }
}