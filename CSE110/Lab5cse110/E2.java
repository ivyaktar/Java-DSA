import java.util.Scanner;
public class E2{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string");
        String str=sc.nextLine();
        String newstr="";
        int len=str.length()-1;
        boolean poli=false;
        
        for (int i=len;i>=0;i-=1){
            char ch=str.charAt(i);
            newstr+=ch;
            
            
        }
        if(newstr.equals(str)){
            poli=true;
        }
        System.out.println(poli);
    
    
    }
}