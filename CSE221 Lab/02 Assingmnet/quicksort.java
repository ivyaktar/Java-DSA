import java.util.Arrays;

public class quicksort {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        sort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    static void sort(int[] nums, int low_i, int high_j) { // two pointers to set the corners.
        if (low_i >= high_j) {
            return;
        }

        int st = low_i; // the pointer who moves forward to right
        int end = high_j; // the pointer who moves forward to left
        int mid = st + (end - st) / 2;
        int pivot = nums[mid];

        // sorted thakle ae sort korbena 
        while (st <= end) {
            while (nums[st] < pivot) { // fixed: was nums[s]
                st++;
            }
            while (nums[end] > pivot) {
                end--;
            }
            if (st <= end) {
                int temp = nums[st];
                nums[st] = nums[end];
                nums[end] = temp;
                st++;
                end--;
            }
        }

        // now pivot is correct index so sort right and left.
        sort(nums, low_i, end);
        sort(nums, st, high_j);
    }
}
