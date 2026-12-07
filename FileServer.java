import java.io.*; 
import java.net.*; 
 
public class FileServer { 
 
    public static void main(String[] args) { 
 
        int port = 5000; 
 
        try { 
            ServerSocket serverSocket = new ServerSocket(port); 
 
            System.out.println("Server started."); 
            System.out.println("Waiting for client..."); 
 
            Socket socket = serverSocket.accept(); 
 
            System.out.println("Client connected."); 
 
            BufferedReader in = new BufferedReader( 
                    new InputStreamReader(socket.getInputStream()) 
            ); 
 
            PrintWriter out = new PrintWriter( 
                    socket.getOutputStream(), true 
            ); 
 
            String fileName = in.readLine(); 
 
 
            File file = new File(fileName); 
 
            if (file.exists() && file.isFile()) { 
 
                BufferedReader fileReader = 
                        new BufferedReader(new FileReader(file)); 
 
                String line; 
 
                out.println("FILE_FOUND"); 
 
                while ((line = fileReader.readLine()) != null) { 
                    out.println(line); 
                } 
 
                out.println("END_OF_FILE"); 
 
                fileReader.close(); 
 
            } else { 
 
                out.println("FILE_NOT_FOUND"); 
            } 
 
            socket.close(); 
            serverSocket.close(); 
 
            System.out.println("Connection closed."); 
 
        } catch (IOException e) { 
 
            System.out.println("Error: " + e.getMessage()); 
        } 
    } 
}