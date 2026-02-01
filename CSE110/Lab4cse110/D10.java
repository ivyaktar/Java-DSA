import java.util.Scanner;
public class D10{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number ");
        int ln=sc.nextInt();
        for (int line=1;line<=ln;line++){
            int space=ln-line; //3..
            
            for (int sp=1;sp<=space;sp++){
                System.out.print(" ");
            }
            int col=2*line-1;
            for (int k=1;k<=col;k++){
                System.out.print(k);
                
            }
            System.out.println();
            
        }
        
        
    
        
    }
}