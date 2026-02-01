import java.io.*;
import java.util.*;

public class E {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        int T = Integer.parseInt(br.readLine().trim());
        
        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            List<int[]> tasks = new ArrayList<>();
            for (int i = 0; i < N; i++) {
                st = new StringTokenizer(br.readLine());
                int s = Integer.parseInt(st.nextToken());
                int e = Integer.parseInt(st.nextToken());
                tasks.add(new int[]{e, s}); // (end, start)
            }

            // sort by end time
            tasks.sort(Comparator.comparingInt(a -> a[0]));

            // ends list (each person's free time), initially M people at -1
            List<Integer> ends = new ArrayList<>();
            for (int i = 0; i < M; i++) {
                ends.add(-1);
            }

            int count = 0;

            for (int[] t : tasks) {
                int e = t[0];
                int s = t[1];

                // find first end >= s (bisect_left)
                int idx = lowerBound(ends, s);

                // need strictly end < s → idx-1 is candidate
                if (idx == 0) {
                    continue; // no one free strictly before s
                }

                // assign to person with largest end < s
                ends.remove(idx - 1);
                insertSorted(ends, e); // insort
                count++;
            }

            System.out.println(count);
        }
    }

    // Equivalent to Python bisect_left (lower_bound)
    static int lowerBound(List<Integer> list, int target) {
        int low = 0, high = list.size();
        while (low < high) {
            int mid = (low + high) / 2;
            if (list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // Equivalent to Python insort (insert while keeping sorted)
    static void insertSorted(List<Integer> list, int value) {
        int idx = lowerBound(list, value);
        list.add(idx, value);
    }
}
