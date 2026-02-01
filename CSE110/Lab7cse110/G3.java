public class G3 {
    public static void main(String[] args) {
        boolean res = isTriangle(3,2,1);
        System.out.println( res );
        triArea(7,5,10);




        
    }
    public static boolean isTriangle(int a,int b,int c){
        if (a+b>c && b+c>a && c+a>b){
            return true;
        }
        else{return false;}

    }
    public static void triArea(int a,int b,int c){
        if (isTriangle(a,b,c)){
            double s=(a+b+c)/2;
            double area=Math.sqrt(s*(s-a)*(s-b)*(s-c));
            System.out.println(area);


        }
        else{
            System.out.println("can't form triangle");
        }
    }

    

    
}
