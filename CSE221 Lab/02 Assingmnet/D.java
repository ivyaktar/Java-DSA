import java.io.*;
import java.util.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int N = Integer.parseInt(br.readLine());
        int[] A = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) A[i] = Integer.parseInt(st.nextToken());

        int M = Integer.parseInt(br.readLine());
        int[] B = new int[M];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) B[i] = Integer.parseInt(st.nextToken());

        int i = 0, j = 0;
        StringBuilder sb = new StringBuilder();

        // Merge both sorted arrays in O(N + M)
        while (i < N && j < M) {
            if (A[i] <= B[j]) {
                sb.append(A[i++]).append(' ');
            } else {
                sb.append(B[j++]).append(' ');
            }
        }

        // Add remaining elements
        while (i < N) sb.append(A[i++]).append(' ');
        while (j < M) sb.append(B[j++]).append(' ');

        out.println(sb.toString().trim());
        out.flush();
    }
}
