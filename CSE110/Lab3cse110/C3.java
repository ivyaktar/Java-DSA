public class C3{

    public static void main (String args[]){
        int i=0;
        int sum=0;
        while (i<=600){
            i+=1;
           
            
            if (i%7==0 && i%9==0){
                sum+=i;
            }
            
            
            
        }
        System.out.println(sum);
    }
}
