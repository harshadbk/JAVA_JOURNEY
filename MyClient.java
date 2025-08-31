import java.rmi.Naming;
import java.util.Scanner;

public class MyClient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("enter 2 numbers :");
            int a = sc.nextInt();
            int b = sc.nextInt();
            Adder stub = (Adder) Naming.lookup("rmi://localhost:4848/ss");
            System.out.println("The addition of 2 numbers is :" + stub.add(a, b));

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
