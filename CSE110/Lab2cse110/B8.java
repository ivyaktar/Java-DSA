public class B8 {
    public static void main(String[] args) {
        int num=30000;
        int age=25;
        int tax=0;

        if (age<18 || num<10000){
            System.out.println("Your tax amounts in 0 Tk");

        }
        if (10000<=num && 20000>=num ){
            tax= (int) (num*5/100);
            //System.out.println("Your tax amounts in " + tax +" "+"Tk");
        }
        if (20000<num ){
            tax= (int) (num*10/100);
        
        }
        System.out.println("Your tax amounts in " + tax +" "+"Tk");
        
    }
    
}
