import java.util.Scanner;
public class A2 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        int end=sc.nextInt();
        if (end<start){
            int temp=start;
            start=end;
            end=temp;
        }
        int prime=0;
        boolean p=false;
        for (int num=start;num<end;num++){
            int c=0;
            for (int j=2;j<num;j++){
                if (num%j==0){
                    c++;

                }   
            }
            if (c==0){
                //p=true;

                prime++;
            }

        }
        System.out.printf("there are %d prime numbers between %d and %d", prime,start,end);
        System.out.println();
    }
    
}
