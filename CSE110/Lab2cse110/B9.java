public class B9 {
    public static void main(String[] args) {
        double a=26.45;
        double b= 0.02;
        double c=13.56;
        double max=a;
        double min=a;
        if (a>max){
            max=a;    
            
        }
        if (a<min){

            min=a;
        }
        if (b>max){
            max=b;
        }
        if (b<min){

            min=b;
        }

    
        if (c>max){
            max=c;
            
        }
        if (c<min){

            min=c;
        }
        System.out.println("Maximum number is "+max);
        System.out.println("Minimum number is "+min);
    
    }
    
}
