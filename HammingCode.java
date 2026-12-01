import java.util.Scanner; 
 
 public class HammingCode { 
 
    public static boolean isPowerOfTwo(int n) { 
        return n > 0 && (n & (n - 1)) == 0; 
    } 
 
    public static void main(String[] args) { 
 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter the number of data bits: "); 
        int m = sc.nextInt(); 
 
        int[] data = new int[m]; 
 
        System.out.println("Enter the data bits:"); 
 
        for (int i = 0; i < m; i++) { 
            data[i] = sc.nextInt(); 
        } 
 
        int r = 0; 
 
        while (Math.pow(2, r) < m + r + 1) { 
            r++; 
        } 
 
        System.out.println("Number of parity bits required: " + r); 
 
        int totalBits = m + r; 
 
        int[] hamming = new int[totalBits + 1]; 
 
        int j = 0; 
 
        for (int i = 1; i <= totalBits; i++) { 
 
            if (!isPowerOfTwo(i)) { 
                hamming[i] = data[j]; 
                j++; 
            } 
        } 
 
 
        for (int p = 0; p < r; p++) { 
 
            int parityPosition = (int) Math.pow(2, p); 
            int parity = 0; 
 
            for (int i = 1; i <= totalBits; i++) { 
 
                if ((i & parityPosition) != 0) { 
                    parity = parity ^ hamming[i]; 
                } 
            } 
 
            hamming[parityPosition] = parity; 
        } 
 
        System.out.println("\nGenerated Hamming Code:"); 
 
        for (int i = totalBits; i >= 1; i--) { 
            System.out.print(hamming[i]); 
        } 
 
        System.out.println("\n\nEnter the received Hamming Code:"); 
 
        int[] received = new int[totalBits + 1]; 
 
        System.out.println("Enter " + totalBits + " bits:"); 
 
        for (int i = totalBits; i >= 1; i--) { 
            received[i] = sc.nextInt(); 
        } 
 
        int errorPosition = 0; 
 
        for (int p = 0; p < r; p++) { 
 
            int parityPosition = (int) Math.pow(2, p); 
            int parity = 0; 
 
            for (int i = 1; i <= totalBits; i++) { 
 
                if ((i & parityPosition) != 0) { 
                    parity = parity ^ received[i]; 
                } 
            } 
 
            if (parity != 0) { 
                errorPosition += parityPosition; 
            } 
        } 
 
        if (errorPosition == 0) { 
 
            System.out.println("\nNo error detected."); 
 
 
        } else { 
 
            System.out.println("\nError detected at position: " 
                    + errorPosition); 
 
            received[errorPosition] = 
                    received[errorPosition] == 0 ? 1 : 0; 
 
            System.out.println("Corrected Hamming Code:"); 
 
            for (int i = totalBits; i >= 1; i--) { 
                System.out.print(received[i]); 
            } 
        } 
 
        sc.close(); 
    } 
 } 
 