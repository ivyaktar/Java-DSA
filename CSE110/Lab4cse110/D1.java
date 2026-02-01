
import java.util.Scanner;
public class D1
{
	public static void main(String[] args) {
	    int max =Integer.MIN_VALUE;
	    int min=Integer.MAX_VALUE;
	    int sum=0;
	    int c=0;
	    int avg=0;
	    Scanner sc=new Scanner (System.in);
	    
		for (int i=1; i<=6; i++){
		      
		      int a= sc.nextInt();
		      if (a%2==0 && a>0){
		          sum+=a;
		          c+=1;
		          if (a>max){
		          max=a;}
		          else if (a<min){
		          min=a;}
		          
		      }
		      
		      
		      else{
		          avg=0;
		      }
		}
		avg=sum/c;
		System.out.printf("Max: %d\nMin: %d\nAverage: %d\n",max,min,avg);
		
	}
}