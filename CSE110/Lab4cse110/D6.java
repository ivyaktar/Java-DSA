import java.util.Scanner;
public class D6{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        
        while (true){
            System.out.print("Enter Number: ");
            int num=sc.nextInt();
            int div=0;
            for (int i=1;i<=num;i++){
                if (num%i==0){
                    div+=1;
                    
                }
            }
            if (num%2!=0){
                break;
            }
            System.out.printf("%d has %d divisors\n",num,div);
            
            
        
        
        }
        
     
    }
}