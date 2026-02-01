import java.util.Scanner;
public class D4{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter an integer N= ");
        int N=sc.nextInt();
        int count=0;
        
        
       
        for (int i=2; ;i++){
            int div=0;
            for (int j=1;j<=i;j++ ){
                if (i%j==0){
                    div +=1;
                
                }
            }
            if (div==2){
                System.out.println(i);
                count++;
            }
                
            
            
            if (count==N){
                break;
            }
            
        }
        //sc.close();
        
    }
}