public class Sq4 {
    public static boolean isValid(BTNode root,String key){
        if (root==null ){
            return false;
        }
        return V(root,key,0);
    }

    public static boolean V(BTNode root,String key,int i){
        boolean lflag=true;
        boolean rflag=true;


        if (i >= key.length() || !root.elem.equals(key.charAt(i))) {
            return false;
        }

        if (root.left != null) {
            lflag = V(root.left, key, i + 1);
        }
        if (root.right != null) {
            rflag = V(root.right, key, i + 1);
        }
        
        return lflag || rflag;
    }

    }
    

