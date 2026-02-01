public class Task6 {

    public static Integer levelSum(BTNode root) {
        if (root == null) {
            return null;
        }
        return sumoddeven(root, 0); }

    private static Integer sumoddeven(BTNode root, int lvl) {
        if (root == null) {
            return 0;}
        
        Integer num = (Integer) root.elem;

        
        if (lvl % 2 == 0) { 
            return -num +sumoddeven(root.left,lvl + 1) + sumoddeven(root.right,lvl + 1);} 
        else { 
            return num + sumoddeven(root.left,lvl + 1) + sumoddeven(root.right,lvl + 1);

        }
    }
}