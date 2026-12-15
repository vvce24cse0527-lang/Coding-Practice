import java.net.*; 
import java.util.Scanner; 
 
public class UDPServer { 
 
    public static void main(String[] args) { 
 
        int port = 5000; 
 
        try { 
            DatagramSocket socket = new DatagramSocket(port); 
 
            Scanner sc = new Scanner(System.in); 
 
            InetAddress clientAddress = 
                    InetAddress.getByName("localhost"); 
 
            int clientPort = 5001; 
 
            System.out.println("UDP Server started."); 
 
            while (true) { 
 
                System.out.print("Enter message: "); 
                String message = sc.nextLine(); 
 
                byte[] data = message.getBytes(); 
 
                DatagramPacket packet = 
                        new DatagramPacket( 
                                data, 
                                data.length, 
                                clientAddress, 
                                clientPort 
                        ); 
 
                socket.send(packet); 
 
                if (message.equalsIgnoreCase("exit")) { 
                    break; 
                } 
            } 
 
            socket.close();  
 
            sc.close(); 
 
        } catch (Exception e) { 
 
            System.out.println("Error: " + e.getMessage()); 
        } 
    } 
}