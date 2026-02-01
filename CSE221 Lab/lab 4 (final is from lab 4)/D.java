import java.util.*;

public class D {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // number of vertices
        int M = sc.nextInt(); // number of edges

        int[] u = new int[M];
        int[] v = new int[M];

        // read first endpoints
        for (int i = 0; i < M; i++) {
            u[i] = sc.nextInt();
        }

        // read second endpoints
        for (int i = 0; i < M; i++) {
            v[i] = sc.nextInt();
        }

        int[] degree = new int[N + 1]; // 1-based indexing

        // count degrees
        for (int i=0;i<N;i++){
            degree[u[i]]++;
            degree[v[i]]++;
        }

        


        for (int i = 0; i < M; i++) {
            degree[u[i]]++;
            degree[v[i]]++;
        }

        int oddCount = 0;
        for (int i = 1; i <= N; i++) {
            if (degree[i] % 2 != 0) oddCount++;
        }

        if (oddCount == 0 || oddCount == 2) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
