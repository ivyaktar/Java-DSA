import java.util.Scanner;
public class D3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int r=sc.nextInt();
        int non=0;
        int neg=0;
        
        
        
        for (int i=1;i<=r;i++){
            System.out.printf("Enter number %d: ",i);
            int num=sc.nextInt();
            if (num>=0){
                non+=1;
                
            }
            else{
                neg+=1;
            }
            
            
        }
        System.out.printf("%d Non-negative Numbers \n%d Negative Numbers",non,neg);
        
    }
}

