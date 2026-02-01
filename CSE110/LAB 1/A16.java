public class A16 {
    public static void main (String arg []){
        int min=3456789;
        int hrs= (min/60);
        int days=hrs/24;
        int years=days/365;
        int dayrem=days%365; // rest of is alternative. so sobcheye boro ta age / devide korbo then same jinish diye mod kore remaining ke devide and mod

        int yrs= min/(60*24*365);
        int remin= min%(60*24*365);
        int dd= remin/(60*24);

        System.out.printf(" %d minutes is approximately %d years and %d days \n", min, yrs, dd );
        
    }
    
}
