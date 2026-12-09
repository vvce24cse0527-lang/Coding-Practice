 
import java.io.*; 
import java.net.*; 
import java.util.Scanner; 
 
public class FileClient { 
 
    public static void main(String[] args) { 
 
        String serverAddress = "localhost"; 
        int port = 5000; 
 
        Scanner sc = new Scanner(System.in); 
 
        try { 
            Socket socket = new Socket(serverAddress, port); 

 
 
            BufferedReader in = new BufferedReader( 
                    new InputStreamReader(socket.getInputStream()) 
            ); 
 
            PrintWriter out = new PrintWriter( 
                    socket.getOutputStream(), true 
            ); 
 
            System.out.print("Enter the file name: "); 
            String fileName = sc.nextLine(); 
 
            out.println(fileName); 
 
            String response = in.readLine(); 
 
            if (response.equals("FILE_FOUND")) { 
 
                System.out.println("\nFile contents:"); 
 
                String line; 
 
                while ((line = in.readLine()) != null) { 
 
                    if (line.equals("END_OF_FILE")) { 
                        break; 
                    } 
 
                    System.out.println(line); 
                } 
 
            } else { 
 
                System.out.println( 
                        "\nFile not found on the server." 
                ); 
            } 
 
            socket.close(); 
 
        } catch (IOException e) { 
 
            System.out.println("Error: " + e.getMessage()); 
        } 
 
        sc.close(); 
    } 
}