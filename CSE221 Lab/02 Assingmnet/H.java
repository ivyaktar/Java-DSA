
import java.io.*;
import java.util.*;

public class H {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for (int i = 0; i < T; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long k = Long.parseLong(st.nextToken());
            long x = Long.parseLong(st.nextToken());

            long ans = k + (k - 1) / (x - 1);
            sb.append(ans).append(' ');
        }

        System.out.println(sb.toString().trim());
    }
}
