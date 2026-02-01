class Node {
    char elem;
    Node left;
    Node right;

    public Node(char elem) {
        this.elem = elem;
        this.left = null;
        this.right = null;
    }

    public Node(char elem, Node left, Node right) {
        this.elem = elem;
        this.left = left;
        this.right = right;
    }
}

public class TreePathValidator {
    
    // Original method that users will call
    public static boolean isValid(Node root, String key) {
        // Start the recursion with index 0
        return isValidHelper(root, key, 0);
    }
    
    // Private helper method that handles the index
    private static boolean isValidHelper(Node root, String key, int index) {
        // Base case: If the root is null, return false
        if (root == null) {
            return false;
        }

        // If we've reached the end of the key
        if (index == key.length()) {
            return false;
        }

        // If the root matches the current character of the key
        if (root.elem == key.charAt(index)) {
            // If it's a leaf node and we've matched the entire key
            if (root.left == null && root.right == null && index == key.length()-1) {
                return true;
            }

            // Recursively check left and right subtrees with next character
            boolean leftValid = isValidHelper(root.left, key, index+1);
            boolean rightValid = isValidHelper(root.right, key, index+1);

            return leftValid || rightValid;
        }

        return false;
    }

    public static void main(String[] args) {
        // Creating the binary tree:
        //         C
        //       /   \
        //      S     R
        //     / \   / \
        //    T   E M   P
        //             /
        //            D
        Node nodeD = new Node('D');
        Node nodeP = new Node('P', nodeD, null);
        Node nodeM = new Node('M');
        Node nodeR = new Node('R', nodeM, nodeP);
        Node nodeT = new Node('T');
        Node nodeE = new Node('E');
        Node nodeS = new Node('S', nodeT, nodeE);
        Node nodeC = new Node('C', nodeS, nodeR);

        // Test Cases
        System.out.println("\nTesting path \"CSE\":");
        System.out.println("Final result: " + isValid(nodeC, "CSE"));  // True (C → S → E)

        System.out.println("\nTesting path \"CRA\":");
        System.out.println("Final result: " + isValid(nodeC, "CRA"));  // False (No valid path for CRA)

        System.out.println("\nTesting path \"CRP\":");
        System.out.println("Final result: " + isValid(nodeC, "CRP"));  // False (P is not a leaf)
    }
}