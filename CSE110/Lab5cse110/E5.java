import java.util.Scanner;
public class E5{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string");
        String str=sc.nextLine();
        int len=str.length();
        
        String vow="aeiou";
        int vowc=0;
        int conc=0;
        String ch="";
        String vh="";
        int constant=0;
        for(int i=0;i<len;i++){
            ch=""+str.charAt(i);
            int ascii=str.charAt(i);
            
            
            for (int v=0;v<vow.length();v++){
                //String vh=""+vow.charAt(v);
                vh=""+vow.charAt(v);
                if (ch.equals(vh)){
                    vowc++;
                    
                }
                
                
                
                
            }
            /*if (ch.equals("a")||ch.equals("e")||ch.equals("i")||ch.equals("o")||ch.equals("u")){
                vowc++;}*/
            
            if ((ascii>=65 && ascii<=90) || (ascii>=97 && ascii<=122)){
                    conc++;
                }
           
            
        }
        
        constant=(conc-vowc);
        if (vowc>0 && constant>0 && vowc%3==0 && constant%5==0){
                System.out.println("Aaarr! Me Plunder!!");
                
        }
        else{
                System.out.println("Blimey! No Plunder!!");

                
        }
      
        
      
    
    
    
    
    
    
    
    
    }
}