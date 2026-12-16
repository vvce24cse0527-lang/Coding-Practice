
import java.net.*;
import java.util.Scanner;
import java.nio.charset.StandardCharsets;

public class UDPServer {

    public static void main(String[] args) {

        int port = 5000;
        int clientPort = 5001;

        try (DatagramSocket socket = new DatagramSocket(port);
             Scanner sc = new Scanner(System.in)) {

            InetAddress clientAddress =
                    InetAddress.getByName("localhost");

            System.out.println("UDP Server started.");

            while (true) {

                System.out.print("Enter message: ");
                String message = sc.nextLine();

                byte[] data =
                        message.getBytes(StandardCharsets.UTF_8);

                DatagramPacket packet = new DatagramPacket(
                        data, data.length,
                        clientAddress, clientPort
                );

                socket.send(packet);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            System.out.println("Server stopped.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
