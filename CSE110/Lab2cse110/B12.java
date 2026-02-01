public class B12 {
    public static void main(String[] args) {
        int a=230;
        int b=200;
        int c=112;
        if (a==b&&b==c){
            System.out.println("All numbers are equal");

        }
        else if (a!=b ^ b!=c){
            System.out.println("Neither all are equal or different");
    

        }
        else {
            System.out.println("All numbers are different");
        }    
        
    }
    
}
