public class B10 {
    public static void main(String[] args) {
        int a= 5;
        int b=5;
        int c=5;
        
        // if if (a==b ^ b==c ^ a==c && (a!=b || b!=c) ){
        
        

        if (a==b && b==c ){

            System.out.println("This is a Equilateral triangle");
            
        }
        else if (a==b ^ b==c ^ a==c ) { //^ a==c && (a!=b || b!=c) 
            System.out.println("This is Isosceles a  triangle");
        }
        else if (a!=b && b!=c){
            System.out.println("This is a Scalene triangle");

        }  
    }
    
}


