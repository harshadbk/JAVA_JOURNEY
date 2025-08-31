// interface 1 for simple methods 

interface i {
    public void greet();
}

// interface 2 for returning the value by methods

interface demo {
    public int add(int a, int b);
}

// interface 3 for default abstract and static method

interface demo2 {
    public void prints();

    default void love() {
        System.out.println("i love aakruti ");
    }

    static void friends() {
        System.out.println("my friend is vedant ");
    }
}

public class lambda_expression {
    public static void main(String[] args) {

        i i1 = new i() {
            public void greet() {
                System.out.println("hellow world my friends ");
            }
        };

        i1.greet();

        demo d = (a, b) -> {
            System.out.println("the addition is :" + (a + b));
            System.out.println("the subtraction is :" + (a - b));
            System.out.println("the multiplication is :" + (a * b));
            return a / b;
        };

        System.out.println("the division is " + d.add(98, 12));

        demo2 d2 = () -> {
            System.out.println("my favourate cricketer is rohit sharma ");
        };

        d2.love();
        demo2.friends();

    }
}
