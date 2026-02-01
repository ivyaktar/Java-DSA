import java.util.Scanner;


public class E7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        String ne1="";
        String ne2="";
        for (int i=0;i<s1.length();i++){
            boolean comon=false;
            for (int j=0;j<s2.length();j++){
                if(s1.charAt(i)==s2.charAt(j)){

                    comon=true;

                }
            


            }
            if(!comon){
            ne1+=(char)(s1.charAt(i)-32);}}

        
        for (int k=0;k<s2.length();k++){
            boolean comon=false;
            for (int l=0;l<s1.length();l++){
                if(s2.charAt(k)==s1.charAt(l)){
                    comon=true;
                   

                    

                }
               

            }
            if(!comon){
                ne2+=(char)(s2.charAt(k)-32);

            }

        }


        System.out.println(ne1+ne2);
    }
    
}
