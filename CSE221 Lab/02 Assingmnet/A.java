import java.io.*;
import java.util.*;

public class A {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int size = Integer.parseInt(st.nextToken());
        int sum = Integer.parseInt(st.nextToken());

        int[] arr = new int[size];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < size; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int leftIndex = 0;
        int rightIndex = size - 1;
        boolean found = false;

        while (leftIndex < rightIndex) {
            long s = (long) arr[leftIndex] + arr[rightIndex];
            if (s == sum) {
                out.println((leftIndex + 1) + " " + (rightIndex + 1));
                found = true;
                break;
            } else if (s < sum) {
                leftIndex++;
            } else {
                rightIndex--;
            }
        }

        if (!found) out.println(-1);
        out.flush();
    }
}
