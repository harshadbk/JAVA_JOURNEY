@FunctionalInterface
interface demo {

    public void sayhellow();

    public static void greet() {
        System.out.println("good morning aakruti ");
    }

    default void love() {
        System.out.println("i love you aakruti ");
    }

}

interface math {
    public int sum(int a, int b);
}

public class simple {
    public static void main(String[] args) {
        demo d = () -> System.out.println("hellow my dear friends ");
        d.sayhellow();

        demo.greet();

        d.love();

        math m = (a, b) -> a + b;

        System.out.println(m.sum(4, 6));

    }
}