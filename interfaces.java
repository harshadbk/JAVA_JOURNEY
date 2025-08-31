
@FunctionalInterface
interface i {
    public void sayhellow();
    // public void saygood();
}

interface sum {
    public int add(int a, int b);
}

interface stringlength {
    public int returnlength(String name);
}

public class interfaces {
    public static void main(String[] args) {
        System.out.println("hellow world ");

        // USING SECOND METHOD

        i i1 = new i() {
            public void sayhellow() {
                System.out.println("hellow world my friends ");
            }
        };

        i i2 = new i() {
            public void sayhellow() {
                System.out.println("hellow aakruti i love you ");
            }
        };

        i2.sayhellow();
        i1.sayhellow();

        // USING THIRD METHOD

        i i3 = () -> {

            System.out.println("i am writting lambda expression in first time ");
        };

        i i4 = () -> System.out.println("aakruti i love you many many times ");

        i3.sayhellow();
        i4.sayhellow();

        sum s = (a, b) -> a + b;

        System.out.println("the addition is " + s.add(12, 78));

        stringlength s1 = a -> a.length();

        System.out.println("the length of string is  " + s1.returnlength("aakruti"));

    }
}

// WE IMPLEMENTS OF INTERFACE BY USING 3 METHODS
// 1) BY USING CLASS AND CALL USING IMPLEMENTS
// 2) USING MAIN METHOD WE USE OBJECT OF INTEFACE AND THERE IMPLEMENTATION IS
// DONE IN MAIN
// 3) USING LAMBDA EXPRESSION
