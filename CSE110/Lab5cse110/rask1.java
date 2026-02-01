import java.util.Scanner;

public class rask1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        boolean found=true;
        char s2= sc.next().charAt(0);
        for (int i=0;i<s1.length();i++){
            
            if (s1.charAt(i)==s2){
                System.out.println(i);
                found=true;
                break;}
                


            
        }
        if (!found){
            System.out.println("Character not found");

        }
        
    }
    
}
