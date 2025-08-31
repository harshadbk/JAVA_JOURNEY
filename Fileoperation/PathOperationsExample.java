package Fileoperation;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;

public class PathOperationsExample {
    public static void main(String[] args) {
        // Define source and target directories
        Path source = Paths.get("source_directory2");
        Path target = Paths.get("target_directory3");

        try {
            // Ensure source and target directories exist
            Files.createDirectories(source);
            Files.createDirectories(target);

            // a. Create a file at source
            Files.createFile(source.resolve("sample.txt"));
            System.out.println("File created at source.");

            // b. Copy a file from source to target
            Files.copy(source.resolve("sample.txt"), target.resolve("sample_copy.txt"));
            System.out.println("File copied from source to target.");

            // c. Move a file from source to target
            Files.move(source.resolve("sample.txt"), target.resolve("sample_moved.txt"));
            System.out.println("File moved from source to target.");

            // d. Delete a file from source
            Files.delete(source.resolve("sample.txt"));
            System.out.println("File deleted from source.");

            // e. Retrieve information about source and target
            System.out.println("Source Directory Info:");
            displayDirectoryInfo(source);
            System.out.println("Target Directory Info:");
            displayDirectoryInfo(target);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void displayDirectoryInfo(Path directory) throws IOException {
        Files.list(directory).forEach(path -> {
            System.out.println("Entry: " + path.getFileName() +
                    ", Is Directory: " + Files.isDirectory(path));
        });
    }

}
