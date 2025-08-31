import java.rmi.Naming;
import java.io.FileOutputStream;

public class RMIClient {
    public static void main(String[] args) {
        try {
            // Assuming FileServer is the remote interface
            FileServer server = (FileServer) Naming.lookup("//localhost/FileServer");
            byte[] fileData = server.dFile("Message.txt"); // Adjust the method name

            if (fileData != null) {
                // Example: Save received data to a file
                FileOutputStream fos = new FileOutputStream("received_file.txt");
                fos.write(fileData);
                fos.close();
                System.out.println("File downloaded successfully.");
            } else {
                System.out.println("Failed to download file.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
