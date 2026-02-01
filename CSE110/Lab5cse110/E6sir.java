import java.util.Scanner;

public class E6sir{
  public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
      String s1=sc.nextLine();
      String backward="";
      String temp="";
      
      int len=s1.length();
      for (int i=0;i<s1.length();i++){
          if (s1.charAt(i)!=' '){
              temp+=s1.charAt(i);
          }
          else {
              backward=temp+" "+backward;
              temp="";
          }
          if (i+1==len){
            backward=temp+" "+backward;
              

          }  
                  
      }
        //backward=temp+" "+backward;
        System.out.println(backward);
          
          
          
          
          
      
     
      
    
    
    
    
    
  }
}

