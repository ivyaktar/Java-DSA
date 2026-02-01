public class secondMax_min {
    public static void main(String[] args) {
        int a = -5;
        int b=4;
        int c= 9;
        int max= Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;
        
        
        
        if (a > max ) {
            max2=max;
            max=a;}
        else if ( a>max2 ){max2=a;}
        
        if (a<min){
            min2=min;
            min=a;
            
        }
        else if ( a<min2 ){min2=a;}

        if ( max<b){
            max2=max;
            max=b;
            
        }
        else if ( b>max2 ){max2=b;}

        if (min>b) {
            min2=min;
            min=b;

        }
        else if ( b<min2 ){min2=b;}

        if (max<c){
            max2=max;
            max=c;
          
        }
        else if ( c>max2 ){max2=c;}

        if (min>c){
            min2=min;
            min=c;

        }
        /*else if ( c<min2 ){min2=c;}

        if (a!=max && a> max2){max2=a;}
        if (b!=max && b>max2){max2=b;}
        if (c!=max && c>max2){max2=c;}
        
        if (a!=min && a< min2){min2=a;}
        if (b!=min && b<min2){min2=b;}
        if (c!=min && c<min2){min2=c;}*/
        
        System.out.println(max2);
        System.out.println(min2);
        System.out.println(max2/min2);
        
    }
        


}



    

        