import java.util.Scanner;

public class F {

    // Function to print insertion order for minimum height BST
    static void printOrder(int[] arr, int start, int end) {
        if (end <start ) {
            return; // base case: no elements in this part
        }

        int mid = (start + end) / 2;  // choose middle element as root
        System.out.print(arr[mid] + " ");  // print the root Preorder
        /*In-order traversal: left → root → right
Pre-order traversal: root → left → right
We need to produce:
Post-order traversal: left → right → root */

        // Recursively do the same for left half
        printOrder(arr, start, mid - 1);

        // Recursively do the same for right half
        printOrder(arr, mid + 1, end);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // read size of array
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt(); // read array elements
        }

        printOrder(arr, 0, N - 1); // start recursion

        sc.close();
    }
}
