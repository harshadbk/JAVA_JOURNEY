import java.util.Map;
import java.util.TreeMap;

public class treemap {
    public static void main(String[] args) {

        Map<Integer, String> m = new TreeMap<>();
        m.put(12, "harshad");
        m.put(95, "aakruti");
        m.put(23, "vedant");
        m.put(89, "sarthak");
        m.put(38, "manish");

        System.out.println(m);

        for (Integer key : m.keySet()) {
            System.out.println(key + ": " + m.get(key));
        }
    }
}