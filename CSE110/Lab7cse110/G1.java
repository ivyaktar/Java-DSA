public class G1 {
    public static void main (String args[]){
        evenChecker(10);
        boolean result = isEven(10);
        System.out.println( result );
        result = isPos(-5);
        System.out.println( result );
        sequence(10);


    }
    public static void evenChecker(int a){
        /* ei method ta void and print er bhitorei so
        eta ar onno code use kora jabena
        */ 
        if (a%2==0){
            System.out.println("Even!!");
        }
        else{System.out.println("0dd");}

    }//b and c;
    /*ei next method duita return dibe sudhu code kore kono print nai
     ei return dibe boolean e so that it is easier to use the code in other 
     method */
    public static boolean isEven(int b){
        if (b%2==0){return true;}
        else{return false;}
    }
    
    public static boolean isPos(int b){
        if (b>0){return true;}
        else{return false;}

    }
    public static void sequence(int n ){
        if (isPos(n)){
            for (int i=0;i<=n;i++){
                if (isEven(i)){
                    System.out.print(i+" ");
                }
            }
        }
        else{
            for (int i=n;i<=-1;i++){
                if (!isEven(i)){
                    System.out.print(i+" ");
                }
            }


        }

    }

}
