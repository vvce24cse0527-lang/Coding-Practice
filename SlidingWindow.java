import java.util.Scanner; 
 
public class SlidingWindow { 
 
    public static void main(String[] args) { 
 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter the total number of frames: "); 
        int totalFrames = sc.nextInt(); 
 
        System.out.print("Enter the window size: "); 
        int windowSize = sc.nextInt(); 
 
        System.out.print("Enter the frame number to simulate loss (-1 for no loss): "); 
        int lostFrame = sc.nextInt(); 
 
        int i = 0; 
 
        while (i < totalFrames) { 
 
            int end = Math.min(i + windowSize, totalFrames); 
 
            System.out.println("\nSending frames:"); 
 
            for (int j = i; j < end; j++) { 
                System.out.println("Frame " + j + " sent."); 
            } 
 
            boolean error = false; 
 
            for (int j = i; j < end; j++) { 
 
                if (j == lostFrame) { 
                    System.out.println("Frame " + j + " lost."); 
                    error = true; 
                    break; 
                } else { 
                    System.out.println("ACK received for Frame " + j); 
                } 
            } 
 
            if (error) { 
 
                System.out.println( 
                        "Retransmitting from Frame " + lostFrame 
                ); 
 
                i = lostFrame; 
                lostFrame = -1; 
 
            } else { 
 
 
                i = end; 
 
                System.out.println( 
                        "Window slides forward." 
                ); 
            } 
        } 
 
        System.out.println("\nAll frames transmitted successfully."); 
 
        sc.close(); 
    } 
} 