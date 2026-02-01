public class HuffmanEncoding {
    public static String getEncoding(Node root, String st) {
        if (root == null || st == null || st.isEmpty()) {
            return "";
        }
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < st.length(); i++) {
            StringBuilder pathHolder = new StringBuilder(); // Use StringBuilder for mutable string
            findCharPath(root, st.charAt(i), "", pathHolder);
            if (pathHolder.length() == 0) {//corner case
                return "";
            }
            result.append(pathHolder.toString());
        }
        return result.toString();
    }

    private static void findCharPath(Node node, char target, String currentPath, StringBuilder pathHolder) {
        if (node == null || pathHolder.length() > 0) {
            return;
        }

        if (node.value != null && node.value == target) {
            pathHolder.append(currentPath);
            return;
        }

        findCharPath(node.left, target, currentPath + "0", pathHolder);
        findCharPath(node.right, target, currentPath + "1", pathHolder);
    }
}
//#############################################################

public static String getEncoding(Node root, String st) {
    if (root == null || st == null || st.isEmpty()) {
        return "";
    }
    StringBuilder result = new StringBuilder();
    for (int i = 0; i < st.length(); i++) {
        String charEncoding = getEncodingg(root, st, i, "");
        if (charEncoding == null) {
            return ""; 
        }
        result.append(charEncoding);
    }
    return result.toString();
}

public static String getEncodingg(Node root, String st, int i, String path) {
    if (root == null) {
        return null;
    }

    if (root.value != null && root.value == st.charAt(i)) {
        return path;
    }

    String rightPath = getEncodingg(root.right, st, i, path + "1");
    if (rightPath != null) {
        return rightPath;
    }

    String leftPath = getEncodingg(root.left, st, i, path + "0");
    if (leftPath != null) {
        return leftPath;
    }

    return null;
}
//#############################################################

public static String getEncoding(Node root, String st) {
    if (root == null || st == null || st.isEmpty()) {
        return "";
    }
    StringBuilder result = new StringBuilder();
    for (int i = 0; i < st.length(); i++) {
        String charEncoding = getEncodingg(root, st, i, "");
        if (charEncoding == null) {
            return ""; 
        }
        result.append(charEncoding);
    }
    return result.toString();
}

public static String getEncodingg(Node root, String st, int i, String path) {
    if (root == null) {
        return null;
    }

    if (root.value != null && root.value == st.charAt(i)) {
        return path;
    }

    // Search right subtree first
    path = getEncodingg(root.right, st, i, path + "1");
    if (path != null) {
        return path;
    }

    // Then search left subtree
    path = getEncodingg(root.left, st, i, path + "0");
    if (path != null) {
        return path;
    }

    return null;
}

// The binary tree, called the Huffman coding tree, has all the possible valid characters as the
// leaves, and all the internal nodes contain None/null.

// Each transition to a left child represents a string 0-value bit.
// Each transition to a right child represents a string 1-value bit.
// The bit representation of a character is the sequence of 0s and 1s you get through the path
// from the root to the leaf holding the character.

// Examples:

// The representation of 'a' would be 0 (since we move only left one time).
// 'n' would be 101 (moving right → left → right).
// 'd' would be 110 (moving right → right → left).
// Node Structure:

// Each node of the Huffman encoding tree has the following properties:

// parent: reference to the parent node (optional and not required to solve the task)
// left: reference to the left child
// right: reference to the right child
// value: a character if it’s a leaf, otherwise None/null
// Task:

// Implement the following recursive function that takes:

// the root of a Huffman encoding tree
// a string text
// and returns a string representing the compressed bit encoding of the input string.

// Note: The parent property of the node is not required to solve the task, but it may help optimize your solution.

// You may:

// Create other recursive helper functions and call them from the main function.
// Use loops inside recursive functions.
// Use other data structures — there are no restrictions in this problem.