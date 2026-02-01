import java.io.*;
import java.util.*;

public class C { // public class with required name
    static class Pair {
        int val, idx;
        Pair(int v, int i) { val = v; idx = i; }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); 
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        Pair[] nums = new Pair[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int v = Integer.parseInt(st.nextToken());
            nums[i] = new Pair(v, i + 1);
        }

        Arrays.sort(nums, (a, b) -> Integer.compare(a.val, b.val));

        boolean found = false;
        for (int i = 0; i < n; i++) {
            int l = i + 1, r = n - 1;
            while (l < r) {
                int sum = nums[i].val + nums[l].val + nums[r].val;
                if (sum == x) {
                    out.println(nums[i].idx + " " + nums[l].idx + " " + nums[r].idx);
                    out.flush();
                    return;
                } else if (sum < x) l++;
                else r--;
            }
        }
        out.println(-1);
        out.flush();
    }
}
