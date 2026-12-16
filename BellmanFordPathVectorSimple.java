
import java.util.*;

public class BellmanFordPathVectorSimple {

    static final int INF = 99999;

    static void bellmanFord(int n, int[][] g, int src) {
        int[] d = new int[n];
        String[] p = new String[n];

        Arrays.fill(d, INF);
        d[src] = 0;
        p[src] = "" + src;

        for (int k = 1; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (g[i][j] != INF && d[i] != INF &&
                        d[i] + g[i][j] < d[j]) {
                        d[j] = d[i] + g[i][j];
                        p[j] = p[i] + " -> " + j;
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] != INF && d[i] != INF &&
                    d[i] + g[i][j] < d[j]) {
                    System.out.println("Negative weight cycle detected.");
                    return;
                }
            }
        }

        System.out.println("\nBellman-Ford Shortest Paths:");
        display(d, p, n);
    }

    static void pathVector(int n, int[][] g, int src) {
        int[] d = new int[n];
        String[] p = new String[n];

        Arrays.fill(d, INF);
        d[src] = 0;
        p[src] = "" + src;

        for (int k = 1; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (g[i][j] != INF && d[i] != INF &&
                        d[i] + g[i][j] < d[j]) {
                        d[j] = d[i] + g[i][j];
                        p[j] = p[i] + " -> " + j;
                    }
                }
            }
        }

        System.out.println("\nPath Vector Routing:");
        display(d, p, n);
    }

    static void display(int[] d, String[] p, int n) {
        for (int i = 0; i < n; i++) {
            if (d[i] == INF)
                System.out.println("To Vertex " + i + ": No path");
            else
                System.out.println("To Vertex " + i +
                    ": Cost = " + d[i] + ", Path = " + p[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        int[][] g = new int[n][n];

        System.out.println("Enter cost matrix (99999 for no connection):");

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                g[i][j] = sc.nextInt();

        System.out.print("Enter source vertex: ");
        int src = sc.nextInt();

        bellmanFord(n, g, src);
        pathVector(n, g, src);

        sc.close();
    }
}
