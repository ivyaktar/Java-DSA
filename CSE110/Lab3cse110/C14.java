public class C14 {
    public static void main(String[] args) {
        int div=0;
        int num=13;
        for (int i=1;i<=num;i++){
            if (num%i==0 ){
                div+=1;
            
                
            }

        }
        if (div==2){
            System.out.println(num+" is a prime number");
        }

    }

}