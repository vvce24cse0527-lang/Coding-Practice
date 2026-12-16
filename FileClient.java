
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileClient {

    public static void main(String[] args) {

        String serverAddress = "localhost";
        int port = 5000;

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter the file name: ");
            String fileName = sc.nextLine();

            try (Socket socket = new Socket(serverAddress, port);
                 BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(
                     socket.getOutputStream(), true)) {

                out.println(fileName);

                String response = in.readLine();

                if ("FILE_FOUND".equals(response)) {

                    System.out.println("\nFile contents:");

                    String line;

                    while ((line = in.readLine()) != null) {
                        System.out.println(line);
                    }

                } else {
                    System.out.println("\nFile not found on the server.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
