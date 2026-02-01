public class B3 {
    public static void main(String[] args) {
        int num = 36;
        if (num%5==0 && num%7==0){
            System.out.println("Divisible by Both");
        }
            
        
        else if (num%5==0 && num%7!=0) {
            System.out.println("Invalid: Divisible by 5 Only");

        }
        else if (num%5!=0 && num%7==0){
            System.out.println("Invalid: Divisible by 7 Only");


        }
        else{
            System.out.println("No");
            
        }
    
    }
    
}
