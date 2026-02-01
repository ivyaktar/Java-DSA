import java.io.*;
import java.util.*;

public class B {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); // scanner class object er moto
        PrintWriter out = new PrintWriter(System.out); // out obj to call flush
        StringTokenizer st = new StringTokenizer(br.readLine()); // breaking the 1st line texts by space
        int sizeA = Integer.parseInt(st.nextToken()); // fetching single integer
        int sizeB = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] A = new int[sizeA];
        int[] B = new int[sizeB];

        st = new StringTokenizer(br.readLine()); // for 2nd line

        for (int i = 0; i < sizeA; i++) {
            A[i] = Integer.parseInt(st.nextToken()); // now it takes text, break by space, and turn into integer
        }

        st = new StringTokenizer(br.readLine()); // for 3rd line

        for (int i = 0; i < sizeB; i++) {
            B[i] = Integer.parseInt(st.nextToken()); // now it takes text, break by space, and turn into integer
        }

        int iA = 0;
        int jB = sizeB - 1;
        boolean found = false;
        int mini = 0;
        int minj = 0;
        long minimum = Long.MAX_VALUE;

        while (iA < sizeA && jB >= 0) {
            long sum = (long) A[iA] + B[jB];
            long diff = Math.abs(sum - k);

            if (diff < minimum) {
                minimum = diff;
                mini = iA;
                minj = jB;
                found = true;
            }

            if (sum > k) {
                jB--;
            } else if (sum < k) {
                iA++;
            } else {
                break;
            }
        }

        if (found) {
            out.println((mini + 1) + " " + (minj + 1));
        } else {
            out.println(-1);
        }

        out.flush();
    }
}
