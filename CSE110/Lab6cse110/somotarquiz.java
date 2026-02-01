import java.util.Scanner;
public class somotarquiz {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();//abccb//aaaaaaaa//abcdfaabbccffggjjk
        String s2="";
        for (int i=0;i<s1.length();i++){
            int found=0;
            for (int j=i+1;j<s1.length();j++){
                if (s1.charAt(i)==s1.charAt(j)){
                    found++;
                    break;
                    

                }/*subset e ba ekta element ekbar e neyar jonno bolle 
                new string e store korar por new tar sathe compare kore abar loop chalai.*/

            }
            for (int k=0;k<s2.length();k++){/*only jokhon same ba nij array er 
                sathe compare hoi tokhon i+1 diye suru hoi j as porer valuer er sathe compare.
                except for this onno sobh jaigai inner loop 0 index ei suru hoi*/
                
                if (s1.charAt(i)==s2.charAt(k)){
                    found=2;
                    break;
                   


                }
                
            }
            if(found<=1){
            s2+=s1.charAt(i);}

        }
        System.out.println(s2);

    }
    
}
