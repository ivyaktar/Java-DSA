public class Q3FALL {
//You are given a binary tree where each node stores a character. 
//You need to generate a key based on the leaf nodes positioned at the even levels from right to left. Your task is to implement a function/method named build_key that takes the root of the binary tree and constructs the key string based on the criteria above and finally returns it.

//     If there are no leaf nodes on even levels, then the function/method should return an empty string.
//     Consider the Node class for Binary Tree already defined with:
    
//     elem (Type: String)
//     left (Type: Node)
//     right (Type: Node)
//     You can use helper functions or extra parameters in the given function if required.
//     You cannot use any other data structures than the given binary tree.
public class Q3FALL {
    public static String build_key(BTNode root) {
        if (root == null || root.elem == null) {
            return "";
        }
        StringBuilder result = new StringBuilder();
        build(root, 0, result);
        return result.toString();
    }

    private static void build(BTNode node, int level, StringBuilder result) {
        if (node == null || node.elem == null) {
            return;
        }

        // Check if current node is a leaf at even level
        if (node.left == null && node.right == null && level % 2 == 0) {
            result.append(node.elem);
            return;
        }

        // Process right first (for right-to-left order)
        if (node.right != null) {
            build(node.right, level + 1, result);
        }

        // Process left next
        if (node.left != null) {
            build(node.left, level + 1, result);
        }
    }
}



    public static String build_key(BTNode root) {
        if (root == null || root.elem == null) {
            return "";
        }
        String s=" ";
         build(root, 0,s);
         return s;
    }

    public static void build(BTNode root, int lvl,String s) {
        
        if (root == null || root.elem == null) {
            return;
        }

        // Process right first (for right-to-left order)
        if (root.right != null) {
            build(root.right.right, lvl + 2,s);
            build(root.right.left, lvl + 2,s);
        }

        // Process left next
        if (root.left != null) {
            build(root.left.left, lvl + 2,s);
            build(root.left.right, lvl + 2,s);
        }

        // Add current node's element
        s += root.elem;

        return ;
    }
}



 class Q3FALL2 {

    public static String build_key(BTNode root) {
        if (root == null || root.elem == null) {
            return "";
        }
        return build(root, 0);
    }

    public static String build(BTNode root, int lvl) {
        String s = "";
        
        if (root == null || root.elem == null) {
            return "";
        }

        // Process right first (for right-to-left order)
        if (root.right != null) {
            s += build(root.right, lvl + 1);
        }

        // Process left next
        if (root.left != null) {
            s += build(root.left, lvl + 1);
        }

        // Only add current node if it's a leaf at even level
        if (root.left == null && root.right == null && lvl % 2 == 0) {
            s += root.elem;
        }

        return s;
    }
}