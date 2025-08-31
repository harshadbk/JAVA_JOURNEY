import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileReadWriteModify {
    public static void main(String[] args) {
        // File path
        String filePath = "sample.txt";
        // Create a file
        createFile(filePath);
        // Read the file
        readFile(filePath);
        // Modify the file (append data)
        modifyFile(filePath, "This is new data.");
        // Read the modified file
        readFile(filePath);
    }

    // Create a new file
    public static void createFile(String filePath) {
        try {
            File file = new File(filePath);
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write("Hello, World!");
            fileWriter.close();
            System.out.println("File created successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read and print the content of the file
    public static void readFile(String filePath) {
        try {
            File file = new File(filePath);
            FileReader fileReader = new FileReader(file);
            int data;
            System.out.println("File content:");
            while ((data = fileReader.read()) != -1) {
                System.out.print((char) data);
            }
            fileReader.close();
            System.out.println(); // Newline for formatting
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void modifyFile(String filePath, String dataToAppend) {
        try {
            File file = new File(filePath);
            FileWriter fileWriter = new FileWriter(file, true); // Append mode
            fileWriter.write(dataToAppend);
            fileWriter.close();
            System.out.println("File modified successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
