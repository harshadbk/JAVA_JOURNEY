import java.util.*;

public class Two_D_array {

    public static void main(String[] args) {
        int $a = 90;
        System.out.println($a);

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the rows in 2d array ");
        int a = sc.nextInt();
        System.out.println("enter the columns in 2d array ");
        int b = sc.nextInt();

        int arr[][] = new int[a][b];

        System.out.println("ENTER " + (a * b) + " ELEMENTS IN AN ARRAY :");

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("ALL ELEMENTS IN 2D ARRAY : ");

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j]);
            }
        }

    }
}