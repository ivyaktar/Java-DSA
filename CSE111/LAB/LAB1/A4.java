import java.util.Scanner;

public class A4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = "";
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            int ascii = (int) ch;

            if (ascii-1 <97) {
                s2 += 'z'; 
            } else {
                s2 += (char) (ascii - 1); // Append the previous character for others
            }
        }
        System.out.println(s2);
    }
}