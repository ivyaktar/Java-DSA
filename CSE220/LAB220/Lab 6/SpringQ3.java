public class SpringQ3 {
    public static boolean issum(BTNode root){
        // Base case: An empty tree is a SumTree
        if (root == null) {
            return true;
        }

        // A leaf node is also considered a SumTree
        if (root.left == null && root.right == null) {
            return true;
        }
        int left=sum(root.left);
        int right=sum(root.right);
        if ((int)root.elem==left+right){
            if (issum(root.left) && issum(root.right)){

            }
        }




    }
    public static int sum(BTNode root){
        if (root==null){ return 0;}
        

        return (int)root.elem+sum(root.left)+sum(root.right);
        
    }
    
}
class Node {
    int elem;
    Node left;
    Node right;

    public Node(int elem, Node left, Node right) {
        this.elem = elem;
        this.left = left;
        this.right = right;
    }
}

public class SumTreeChecker {
    public static boolean isSumTree(Node root) {
        // Base case: An empty tree is a SumTree
        if (root == null) {
            return true;
        }

        // A leaf node is also considered a SumTree
        if (root.left == null && root.right == null) {
            return true;
        }

        // Calculate the sum of the left subtree
        int leftSum = subtreeSum(root.left);

        // Calculate the sum of the right subtree
        int rightSum = subtreeSum(root.right);

        // Check if current node's value equals the sum of its left and right subtree
        // Also recursively check if left and right subtrees are SumTrees
        return (root.elem == leftSum + rightSum) && isSumTree(root.left) && isSumTree(root.right);
    }

    private static int subtreeSum(Node node) {
        // Base case: null node contributes 0 to the sum
        if (node == null) {
            return 0;
        }

        // Return sum of this node and all nodes in its left and right subtree
        return node.elem + subtreeSum(node.left) + subtreeSum(node.right);
    }

    public static void main(String[] args) {
        // Creating a SumTree:
        //       26
        //      /  \
        //     10   3
        //    /  \   \
        //   4    6   3
        Node root = new Node(26,
                        new Node(10,
                            new Node(4, null, null),
                            new Node(6, null, null)),
                        new Node(3,
                            null,
                            new Node(3, null, null)));

        System.out.println(isSumTree(root));  // Output: true

        Node node26 = root;
        Node node10 = root.left;
        Node node3 = root.right;

        System.out.println("Node 26:");
        int leftSum26 = subtreeSum(node26.left);
        int rightSum26 = subtreeSum(node26.right);
        System.out.printf("Sum of left(%d) + sum of right(%d) = %d%n", 
                         leftSum26, rightSum26, node26.elem);

        System.out.println("\nNode 10:");
        int leftSum10 = subtreeSum(node10.left);
        int rightSum10 = subtreeSum(node10.right);
        System.out.printf("Sum of left(%d) + sum of right(%d) = %d%n", 
                         leftSum10, rightSum10, node10.elem);

        System.out.println("\nNode 3:");
        int leftSum3 = subtreeSum(node3.left);
        int rightSum3 = subtreeSum(node3.right);
        System.out.printf("Sum of left(%d) + sum of right(%d) = %d%n", 
                         leftSum3, rightSum3, node3.elem);
    }
}

// Given a Binary Tree, complete a function that finds if the given Binary Tree is a SumTree or not.

// A SumTree is a Binary Tree where the value of a node is equal to the sum of the nodes present in its left subtree and right subtree.
// An empty tree is SumTree and the sum of an empty tree can be considered as 0.
// A leaf node is also considered as SumTree.
// The function should return True if it is a SumTree and otherwise False.

// Consider the Node class for Binary Tree already defined with elem, left and right variables.

// You can use helper functions.YOU CANNOT USE LIST OR DICTIONARY, any built-in function, or global variables.