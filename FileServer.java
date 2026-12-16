
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class FileServer {

    public static void main(String[] args) {

        int port = 5000;
        Path folder = Paths.get("server_files").toAbsolutePath().normalize();

        try {
            Files.createDirectories(folder);

            ServerSocket serverSocket = new ServerSocket(port);

            System.out.println("Server started.");
            System.out.println("Waiting for client...");

            while (true) {

                try (Socket socket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(
                         new InputStreamReader(socket.getInputStream()));
                     PrintWriter out = new PrintWriter(
                         socket.getOutputStream(), true)) {

                    System.out.println("Client connected.");

                    String fileName = in.readLine();

                    if (fileName == null || fileName.isBlank()
                            || !Paths.get(fileName).getFileName().toString()
                                    .equals(fileName)) {
                        out.println("FILE_NOT_FOUND");
                        continue;
                    }

                    Path file = folder.resolve(fileName).normalize();

                    if (Files.exists(file) && Files.isRegularFile(file)
                            && file.startsWith(folder)) {

                        out.println("FILE_FOUND");

                        try (BufferedReader reader = Files.newBufferedReader(
                                file, StandardCharsets.UTF_8)) {

                            String line;

                            while ((line = reader.readLine()) != null) {
                                out.println(line);
                            }
                        }

                        System.out.println("File sent: " + fileName);

                    } else {
                        out.println("FILE_NOT_FOUND");
                        System.out.println("File not found: " + fileName);
                    }

                } catch (IOException e) {
                    System.out.println("Client error: " + e.getMessage());
                }

                System.out.println("Waiting for next client...");
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
