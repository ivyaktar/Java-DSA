// Complete the sumTree method
public class Task3 {

        //===================================TASK#3===================================
        // This method takes only 1 parameter which is root of the given tree
        // This method returns an Integer
        // At times you may need to typeCast root.elem to Integer
        // You can use extra helper private static methods as per need
        public static Integer sumTree( BTNode root ){

            return (Integer)root.elem + sumT(root.left,1)+sumT(root.right,1);
        }
        public static Integer sumT( BTNode root,int lvl ){
            if (root==null){
                return 0;
            }
            Integer num=(Integer) root.elem;

            

            return num%lvl+ sumT(root.left,lvl+1)+sumT(root.right,lvl+1);}

            
        //============================================================================

}
