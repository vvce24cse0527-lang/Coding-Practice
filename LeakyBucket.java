
import java.util.Scanner;

public class LeakyBucket {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the bucket capacity: ");
        int capacity = sc.nextInt();

        System.out.print("Enter the output rate: ");
        int outputRate = sc.nextInt();

        System.out.print("Enter the number of packets: ");
        int n = sc.nextInt();

        if (capacity <= 0 || outputRate <= 0 || n < 0) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }

        int bucket = 0;

        for (int i = 1; i <= n; i++) {

            System.out.println("Enter size of packet " + i + ": ");
            int packet = sc.nextInt();

            if (packet <= 0) {
                System.out.println("Invalid packet size.");
                continue;
            }

            System.out.println("\nPacket " + i + " arrived: " + packet);

            if (packet <= capacity - bucket) {

                bucket += packet;
                System.out.println("Packet added to bucket.");

            } else {

                int overflow = packet - (capacity - bucket);

                bucket = capacity;

                System.out.println(
                    "Bucket overflow: " + overflow +
                    " unit(s) discarded."
                );
            }

            System.out.println("Packets in bucket: " + bucket);

            if (bucket > 0) {

                int transmitted = Math.min(bucket, outputRate);

                bucket -= transmitted;

                System.out.println("Packets transmitted: " + transmitted);
                System.out.println("Packets remaining: " + bucket);
            }
        }

        while (bucket > 0) {

            int transmitted = Math.min(bucket, outputRate);

            bucket -= transmitted;

            System.out.println("\nPackets transmitted: " + transmitted);
            System.out.println("Packets remaining: " + bucket);
        }

        System.out.println("\nAll packets processed successfully.");

        sc.close();
    }
}
