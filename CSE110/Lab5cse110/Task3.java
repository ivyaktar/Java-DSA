public class Task3 {
    public static void main(String[] args) {
        char c1 = 'A';
        String s1=""+c1;

        System.out.println(s1.charAt(0)+"2");
        String s2 = "019102";
        int num=s2.charAt(2);
        int numeric=num-48;//subtract 48 from the ASCII value of the numeric character to convert to its integer number
        int sum=numeric+10;
        System.out.println(num);

        

        
    }
    
}
