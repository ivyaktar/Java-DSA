public class C6{
    public static void main (String args[]){
        int y=0;
        int i=0;
        int sum=0;
        while (i<10) {
            i++;
            if (i%2==0){
                y=(-1)*i*i;
            }
            else{
                y=i*i;
            }
            sum+=y;
            
        }
        System.out.println(sum);
    }
}