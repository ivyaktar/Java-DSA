import java.util.Scanner;

public class G {

    // Recursive function to print post-order
    /*In-order traversal: left → root → right
Pre-order traversal: root → left → right
We need to produce:
Post-order traversal: left → right → root */

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int N = sc.nextInt();
    int[] inOrder = new int[N];
    int[] preOrder = new int[N];

    for (int i = 0; i < N; i++) {
        inOrder[i] = sc.nextInt();
    }
    for (int i = 0; i < N; i++) {
        preOrder[i] = sc.nextInt();
    }

    int[] preIndex = {0}; // Using array to pass index by reference
    printPostOrder(inOrder, preOrder, 0, N - 1, preIndex);

    sc.close();
}

    static void printPostOrder(int[] inOrder, int[] preOrder, int inStart, int inEnd, int[] preIndex) {
        if (inStart > inEnd) {
            return; // base case: no elements
        }

        // The current root is at preOrder[preIndex[0]]
        int root = preOrder[preIndex[0]];
        preIndex[0]++; // move to next root in preOrder

        // Find root in inOrder array
        int rootIndex = inStart;
        while (rootIndex <= inEnd && inOrder[rootIndex] != root) {
            rootIndex++;
        }

        // Recursively process left subtree
        printPostOrder(inOrder, preOrder, inStart, rootIndex - 1, preIndex);

        // Recursively process right subtree
        printPostOrder(inOrder, preOrder, rootIndex + 1, inEnd, preIndex);

        // Print root after left and right (post-order)
        System.out.print(root + " ");
    }

    
}
