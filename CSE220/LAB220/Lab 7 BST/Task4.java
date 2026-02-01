// Complete the sumOfLeaves method
public class Task4 {

    //===================================TASK#4======================
    // This method takes only one parameter
    // it is root of the given tree
    // You can use extra helper private static methods as per need
    public static Integer mirrorSum( BSTNode root ){

        BSTNode temp=root;
        if (temp==null){
            return 0;
        }
        return findmirror(temp.left,temp.right);

    
    //===============================================================


}
private static int findmirror(BSTNode left, BSTNode right) {
    if (left==null || right==null){
        return 0;
    }
    int tempsum=left.elem+right.elem;
    
    return tempsum + findmirror(left.left, right.right)   + findmirror(left.right, right.left);
    

}
}
