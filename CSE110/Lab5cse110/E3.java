import java.util.Scanner;
public class E3{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string");
        String st=sc.nextLine();
        System.out.println("enter another string");
        String s1=sc.nextLine();
        String str=st+s1;

        
        int len=str.length();
       
        String newstr="";
        for (int i=0;i<len;i++){
            
            int ascii=(int)str.charAt(i);
            if(ascii>=64 && ascii<=90 || ascii>=97 && ascii<=122){
                newstr+=str.charAt(i);
                //if (i+1==len){
                //System.out.print(newstr);
                
                
                
            }
            
                
            
            else{
                System.out.print(newstr);

                System.out.println();


                newstr="";
            }
            
        }
        
    
    
    }
}
