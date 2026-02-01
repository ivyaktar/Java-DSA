public class C12 {
    //1st er digit chaile / and last er digit chaile mod. koto diye mod or devide either thing depends on joto baad deya lagbe for getting the first or last digit otogula 0 after 1(i.e 100).
    public static void main (String args []){
        int num=32768;
        int mod=0;
        for (int i=num;i>0;i/=10){
            mod=i%10;
            if (i/10!=0){
            System.out.printf(mod+",");
            }
            if (i/10==0){
                System.out.println(mod);
            }

        }
        
    }

}





