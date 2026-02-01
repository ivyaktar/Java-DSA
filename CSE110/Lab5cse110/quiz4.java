import java.util.Scanner;
public class quiz4 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2="";
        int num=0;
        for (int i=0;i<s1.length();i++){
            int ch=(int)s1.charAt(i);
            if (ch%2==0){
                s2+=(char)ch;

            }
            else{
                
                s2+=ch+2;
            }
        }
        System.out.println(s2);


    }
    
}
