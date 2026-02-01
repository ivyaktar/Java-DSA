public class second_Max_Min {

    public static void main(String[] args) {
        int a = -5;
        int b=4;
        int c= 9;
        int max= Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;
        if (a>max){max=a;}
        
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


        

        if (a!=max && a> max2){max2=a;}
        if (b!=max && b>max2){max2=b;}
        if (c!=max && c>max2){max2=c;}
        
        if (a!=min && a< min2){min2=a;}
        if (b!=min && b<min2){min2=b;}
        if (c!=min && c<min2){min2=c;}
        System.out.println(max2);
        System.out.println(min2);
        System.out.println(max2/min2);
    }
}
