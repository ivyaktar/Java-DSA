// Complete the convertMirror method
public class Task1 {

    //======================TASK#1======================
    // This method takes only 1 parameter which is root
    // You'll need to create a new Mirrored Tree and return the new root
    public static BTNode convertMirror( BTNode root ){
        // TO DO
        if (root==null){
            return null;
        }
        BTNode convert=root.right;
        root.right=root.left;
        root.left=convert;
        convertMirror(root.left);
        convertMirror(root.right);




        return root; 
    }
    //==================================================

}
