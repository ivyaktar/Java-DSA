import java.util.Scanner;
public class D7{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N= ");
        int N=sc.nextInt();
        for (int i=1; i<=N;i++){
            int oddc=0;
            int sum=0;
            
            int X=sc.nextInt();
            int Y=sc.nextInt();
            for (int j=X; ;j++){
                if (oddc==Y){
                    break;
                }
                if (j%2!=0){
                    sum+=j;
                    oddc+=1;
                }
                
            } 
            System.out.println(sum);
            
            
            
        }
        
        
        
     
    }
}