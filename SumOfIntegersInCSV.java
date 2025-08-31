import java.io.*;
import java.util.Scanner;

public class SumOfIntegersInCSV {
    public static void main(String[] args) {

        try (PrintWriter writer = new PrintWriter(new File("my_integers.csv"))) {
            for (int i = 10; i <= 20; i++) {
                writer.print(i);
                if (i < 20) {
                    writer.print(",");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
        try (Scanner scanner = new Scanner(new File("my_integers.csv"))) {
            scanner.useDelimiter(",");
            int sum = 0;
            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    int num = scanner.nextInt();
                    sum += num;
                }
            }
            System.out.println("Sum of integers in the CSV file: " + sum);
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
    }
}
