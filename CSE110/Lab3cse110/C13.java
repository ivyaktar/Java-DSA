public class C13{
    public static void main (String args []){
        int num=32768;
        int count=0;
        int r=0;
        int hundred=1;
        int a=0;
        for (int c=num;c>0;c/=10){
            count+=1;
            hundred*=10;
        }
        for (int i=1;i<=count;i++ ){
            hundred/=10;
            a=num/hundred;
            num=num%(hundred);
           
            if (num%10!=0){
                System.out.print(a+",");
            }
            if (num%10==0){
                System.out.println(a);
            }
        }
        
        
    }

}