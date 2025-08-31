interface i {
    void sayhellow();

    public static int add(int a, int b) {
        return a + b;
    }
}

public class lambdademo {
    public static void main(String[] args) {
        i i1 = new i() {
            public void sayhellow() {
                System.out.println(78);
            }
        };

        i1.sayhellow();

        i i2 = () -> System.out.println("Hello, world");
        i2.sayhellow();

        System.out.println(i.add(12, 23));
    }
}
