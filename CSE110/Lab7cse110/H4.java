public class H4 {
    public static void main (String args[]){
        boolean check = isHappyNumber(82);
        System.out.println(check);


    }
    public static boolean isHappyNumber (int n){
        int sum;

        while (n != 1 && n != 4) {
            sum=0;


            
            for (int j=n; j>=1;j=j/10){
                int n1=j%10;
                sum+=n1*n1;

            }
            n=sum;
            if (n==1){
                return true;
            }
        }
        
        
        return false;
        

    }

    
}
