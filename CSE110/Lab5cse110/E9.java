import java.util.Scanner;
public class E9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String pass=sc.nextLine();
        boolean strong=false;
        int c1=0;
        int c2=0;
        int c3=0;
        int c4=0;
        for (int i=0;i<pass.length();i++ ){
            int ascii=(int)pass.charAt(i);
            if (ascii>=65 && ascii<=90){
                c1++;
            }
            if (ascii>=97 && ascii<=122){
                c2++;
            }
            if (ascii>=48 && ascii<=57){
                c3++;
            }
            else{
                c4++;
            }
        }
        if (c1>=1 && c2>=1 && c3>=1 && c4>=1){
            System.out.println("True");

        }
        else{
            System.out.println("False");

            
        }
        
    }
    
}
