import java.util.Scanner;


public class E6{
  public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
      String str=sc.nextLine();
      String newstr="";
      
      int len=str.length();
      int end = len; // Marks the end of the current word
      for (int i=len-1;i>=0;i--){
          
          //int ascii= (int)str.charAt(i);
          if (str.charAt(i)==' '){
              for (int j=i+1;j<i;j++){
                  int as2=(int)str.charAt(j);
                  newstr+=str.charAt(j);
                  
                  if (as2==32){
                    newstr+=' ';
                    
                    
                  }
                  
              }
              
          
          }
          

          
          
          
      }
      for (int j = 0; j < end; j++) {
        newstr += str.charAt(j);}

      System.out.println(newstr);  
      
    
    
    
    
    
  }
}

