import java.util.*;

public class takinguserinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("now we taking user input and perform addition of three numbers ");
        System.out.println("enter two numbers ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = a + b;
        System.out.println("the addition of two numbers is " + c);
    }
}