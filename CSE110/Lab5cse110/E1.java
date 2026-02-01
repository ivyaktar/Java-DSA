import java.util.Scanner;
public class E1{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string");
        String cas=sc.nextLine();
        String newcas="";
        for (int i=0;i<cas.length();i++){
            int c=(int)cas.charAt(i);
            if (c>=97 && c<=122){
                int asci=c-32;
                
                char ch=(char)asci;
                newcas+=ch;
                
            }
            else{
                newcas+=(char)c;
            }
            
            
            
        }
        System.out.println(newcas);
        
        
        
        
    }
}