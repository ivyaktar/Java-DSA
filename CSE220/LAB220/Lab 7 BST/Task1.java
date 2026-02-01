public class Task1 {
    public static Integer lowestCommonAncestor(BSTNode root, Integer x, Integer y) {
        BSTNode temp = root;

        while(temp!= null) {
            if(x< temp.elem && y< temp.elem) {
                temp=temp.left;
            }
            else if(x >temp.elem && y>temp.elem) {
                temp = temp.right;
            }
            else {
                return temp.elem;
            }
        }
        return null; 
    }
    

}

