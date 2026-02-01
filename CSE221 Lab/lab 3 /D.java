import java.io.*;
import java.util.*;

public class D {
    static final long MOD = 1000000007;

    public static long[][] multiply(long[][] A, long[][] B) {
        long[][] C = new long[2][2];
        C[0][0] = (A[0][0]*B[0][0] + A[0][1]*B[1][0]) % MOD;
        C[0][1] = (A[0][0]*B[0][1] + A[0][1]*B[1][1]) % MOD;
        C[1][0] = (A[1][0]*B[0][0] + A[1][1]*B[1][0]) % MOD;
        C[1][1] = (A[1][0]*B[0][1] + A[1][1]*B[1][1]) % MOD;
        return C;
    }

    public static long[][] powerMatrix(long[][] A, long X) {
        long[][] result = { {1,0}, {0,1} };
        long[][] base = A;

        while (X > 0) {
            if ((X % 2) == 1) result = multiply(result, base);
            base = multiply(base, base);
            X = X / 2;
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int t = 0; t < T; t++) {
            String[] parts = br.readLine().split(" ");
            long[][] A = new long[2][2];
            A[0][0] = Long.parseLong(parts[0]) % MOD;
            A[0][1] = Long.parseLong(parts[1]) % MOD;
            A[1][0] = Long.parseLong(parts[2]) % MOD;
            A[1][1] = Long.parseLong(parts[3]) % MOD;

            long X = Long.parseLong(br.readLine());

            long[][] ans = powerMatrix(A, X);

            sb.append(ans[0][0]).append(" ").append(ans[0][1]).append("\n");
            sb.append(ans[1][0]).append(" ").append(ans[1][1]).append("\n");
        }

        System.out.print(sb);
    }
}
