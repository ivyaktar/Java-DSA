import java.util.*;

public class BinaryTreePreorder {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        int[] inorder = new int[N];
        int[] postorder = new int[N];
        
        for (int i = 0; i < N; i++) inorder[i] = sc.nextInt();
        for (int i = 0; i < N; i++) postorder[i] = sc.nextInt();
        
        // Call recursive function
        printPreorder(inorder, postorder, 0, N - 1, 0, N - 1);
    }
    
    // Recursive function to print pre-order
    static void printPreorder(int[] inorder, int[] postorder, int inStart, int inEnd, int postStart, int postEnd) {
        if (inStart > inEnd || postStart > postEnd) return; // Base case
        
        int root = postorder[postEnd]; // Root is last element of post-order
        System.out.print(root + " ");  // Print root first (pre-order)
        
        // Find root index in inorder array
        int rootIndex = inStart;
        for (int i = inStart; i <= inEnd; i++) {
            if (inorder[i] == root) {
                rootIndex = i;
                break;
            }
        }
        
        int leftSize = rootIndex - inStart;  // Size of left subtree
        
        // Recurse for left subtree
        printPreorder(inorder, postorder, inStart, rootIndex - 1, postStart, postStart + leftSize - 1);
        // Recurse for right subtree
        printPreorder(inorder, postorder, rootIndex + 1, inEnd, postStart + leftSize, postEnd - 1);
    }
}
