// Complete the sumOfLeaves method
import java.util.Arrays;
public class Task2 {

    //===================================TASK#2===================================
    // This method takes only 2 parameters
    // 1st one is root
    // 2nd one is an Integer
    // You'll need to find the path from the root to a node containing the Integer
    // return the path as a String
    public static String findPath( BSTNode root, Integer key ){
        if (root==null){
            return "No Path Found";

        }
        Integer [] path= new Integer [50];
        Integer c=0;

        if (!find(root, key, path, c)) {
            return "No Path Found";


        }
        return Arrays.toString(path);



    }
  
    private static boolean find(BSTNode root, Integer key, int[] path, Integer c) {
        if (root == null) {
            return false;
        }
        path[c]=root.elem;
        c++;
    
        if (root.elem==key){
            System.out.print(Arrays.toString(path));
    
        }
        return true;
    
        if ((root.elem > key && find( root.left,  key, path, c)) ||(root.elem < key && find( root.right,  key, path,  c)))
         {
        return true; }
    
        return false;
    }
    
    
        //============================================================================
    
    
    
   
}
