public class flowI{
    public static void main(String arg []){
        int a =5;
        int b= 6;
        int c=7;
        int z=a; //z er moddhe a variable theke value kete rakhsi a faka hoise
        a=c; // faka a variable e c '' theke value kete rakhsi c faka
        c=b; // c te b theke value ta extract kore rakhsi b faka
        

        b=z;// faka b te a er value boshanor jonno ekhon a jei variable e a ase oita dite hobe not a itself cause a er moddhe onno kisu ase.


        

        System.out.printf("%d\n%d\n%d\n",a,b,c);

    }
}

public class taxe{
    public static void main(String args[]){
        int t= 20000;
        double tax= 3000+ t*(2.5/100);
        System.out.println(tax);

    }

}