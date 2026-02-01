import java.util.Scanner;
public class E4{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        //System.out.println("enter a string");
        String str=sc.nextLine();
        int len=str.length();
        String newstr="";
        
        for (int i=len-1;i>=0;i--){
            int ascii=(int)str.charAt(i);
            newstr+=(char)ascii;
            
        }
        System.out.println(newstr);
        
      
    
    
    }
}