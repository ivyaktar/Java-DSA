import java.util.Scanner;
public class D11{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Start: ");
        int start=sc.nextInt();
        System.out.print("End: ");
        
        int end=sc.nextInt();
        System.out.println("Armstrong numbers: ");
        for (int num=start;num<=end;num++){
            int digit=0;
            double sum=0;
            int ne=0;
            for (int j=num;j>1;j/=10){
                digit+=1;}
            for (int k=num;k>1;k/=10){    
                ne=k%10;//1--->k=37;
                sum+=Math.pow(ne,digit);
                
                
            }
            if (sum==num){
                System.out.println(num);
            }
        }
        
    
        
        
    
        
    }
}