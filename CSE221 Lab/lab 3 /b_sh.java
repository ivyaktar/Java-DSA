import java.io.*;
import java.util.*;

public class b_sh {

    // Merge two sorted lists into one sorted list
    static List<Integer> merge(List<Integer> left, List<Integer> right) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i) <= right.get(j)) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        // add leftovers
        while (i < left.size()) {
            result.add(left.get(i++));
        }
        while (j < right.size()) {
            result.add(right.get(j++));
        }

        return result;
    }

    // Works like Python bisect_left
    static int lowerBound(List<Integer> arr, double target) {
        int low = 0, high = arr.size();
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // Works like Python bisect_right
    static int upperBound(List<Integer> arr, double target) {
        int low = 0, high = arr.size();
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr.get(mid) <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // Merge sort + count logic
    static Result mergeSortAndCount(List<Integer> arr) {
        if (arr.size() <= 1) {
            return new Result(arr, 0);
        }

        int mid = arr.size() / 2;
        List<Integer> left = new ArrayList<>(arr.subList(0, mid));
        List<Integer> right = new ArrayList<>(arr.subList(mid, arr.size()));

        Result leftAns = mergeSortAndCount(left);
        Result rightAns = mergeSortAndCount(right);

        List<Integer> sortedLeft = leftAns.list;
        List<Integer> sortedRight = rightAns.list;
        long count = leftAns.count + rightAns.count;

        // Count valid pairs between left and right
        for (int x : sortedLeft) {
            if (x > 0) {
                double root = Math.sqrt(x);
                int L = upperBound(sortedRight, -root);
                int R = lowerBound(sortedRight, root);
                count += (R - L);
            }
        }

        // Merge both halves
        List<Integer> merged = merge(sortedLeft, sortedRight);
        return new Result(merged, count);
    }

    // Helper class to return 2 values at once
    static class Result {
        List<Integer> list;
        long count;
        Result(List<Integer> l, long c) {
            list = l;
            count = c;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        List<Integer> arr = new ArrayList<>();

        String[] input = br.readLine().split(" ");
        for (int i = 0; i < n; i++) {
            arr.add(Integer.parseInt(input[i]));
        }

        Result ans = mergeSortAndCount(arr);
        System.out.println(ans.count);
    }
}
