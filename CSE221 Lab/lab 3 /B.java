import java.io.*;
import java.util.*;

public class B {

    // Find first index where value > target  (upper bound)
    static int upperBound(ArrayList<Long> list, long target) {
        int low = 0, high = list.size();
        while (low < high) {
            int mid = (low + high) / 2;
            if (list.get(mid) <= target) low = mid + 1;
            else high = mid;
        }
        return low;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] input = br.readLine().split(" ");

        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Long.parseLong(input[i]);
        }

        ArrayList<Long> sorted = new ArrayList<>();
        long count = 0;

        // Traverse from RIGHT to LEFT
        for (int j = n - 1; j >= 0; j--) {
            long sq = arr[j] * arr[j];               // A[j]^2
            int index = upperBound(sorted, sq);      // first position > sq
            count += (sorted.size() - index);        // all right of it are valid

            // Insert arr[j] into sorted list (keeping order)
            int pos = upperBound(sorted, arr[j] - 1);
            sorted.add(pos, arr[j]);  // shifting is ok, total remains NlogN
        }

        System.out.println(count);
    }
}
