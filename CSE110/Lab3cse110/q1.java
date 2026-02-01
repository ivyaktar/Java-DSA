public class q1 {
    public static void main(String args[]){
        int num=10;
        int sum=0;
        for (int i=1; i<=num;i++){
            if (num%i==0 && i%2==0){
                sum+=i;
            }
        }
        System.out.println("sum is " +sum);
        if (sum%3==0){
            System.out.println("sum is divisibly by 3 ");
        }
        else{
            System.out.println("sum is not divisibly by 3 ");
        }


    }
    
}
