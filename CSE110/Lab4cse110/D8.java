import java.util.Scanner;
public class D8{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter = ");
        int l=sc.nextInt();
        int w=sc.nextInt();
        for (int i=1; i<=w;i++){
            for (int j=1; j<=l;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        
    }
}