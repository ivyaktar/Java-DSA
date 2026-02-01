import java.util.Scanner;

public class E8{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1= sc.nextLine();
        String s2="";
        int count=0;

        
        for (int i=0;i<s1.length();i++){
            int ch=(int)s1.charAt(i);
            if (ch>=65 && ch<=90 || ch>=97 && ch<=122){
                count++;
                if (count%2==0){
                    if (ch>=97 && ch<=122){
                        s2+=(char)(ch-32);
                    }
                    else { // Already uppercase
                        s2 += (char) ch;}
                }
                else {//odd hole
                if (ch>=65 && ch<=90){
                    s2+=(char)(s1.charAt(i)+32);

                    }
                else{
                    s2+=(char)ch;
                }
                }

                
            }
            else{
                s2+=s1.charAt(i);
            }
        


        }

        System.out.println(s2);




        }

}

    




