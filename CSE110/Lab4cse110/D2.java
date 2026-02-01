import java.util.Scanner;
public class D2{
    public static void main(String[] args){
        Scanner sc= new Scanner (System.in);
        int sq=0;
        for (;;){
            System.out.print("enter a number: ");
            int num=sc.nextInt();
            if (num<0){
                break;
            }
            sq=num*num;
            System.out.printf("%d^2=  %d\n",num,sq);
            
        }
    }
    
}
