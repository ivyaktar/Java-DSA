import java.util.Scanner;
public class D9{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        //System.out.print("enter a number ");
        int n=sc.nextInt();
        for (int line=1;line<=n;line++){
            
            int sp=n-line;
            for (int space=1;space<=sp;space++){
                System.out.print(" ");
            }
            for (int c=1;c<=line;c++){
                System.out.print(c);
            }
            System.out.println();
            
            
        }
        
        
        
    }
}