import java.util.Scanner;


public class A3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        int num=0;
        String s3="";
        for (int i=0;i<s1.length();i++){
            
            int ascii= (int)(s1.charAt(i));

            s3+=s1.charAt(i);
            if (i+1==(s1.length())){
                s3+=" ";
            }
            if (65<=ascii && ascii<=90 || 97<=ascii && ascii<=122){
                num+=ascii;
            }


        }
        
        for (int j=0;j<s2.length();j++){
            s3+=s2.charAt(j);
            int ascii= (int)(s2.charAt(j));
            if (65<=ascii && ascii<=90 || 97<=ascii && ascii<=122){
                num+=ascii;
            }



        }
        System.out.println(s3);
        System.out.println(num);

        
    }

    
}
