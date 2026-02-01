public class H5 {
    public static void main(String args[]){
        int decimal = toDecimal("1010");
        //System.out.println(decimal);

        String hex = toHex(decimal);
        System.out.println(hex);


    } 
    public static int toDecimal(String s){
        int sum=0;
        for (int i=0;i<s.length();i++){
            int n= (int)(s.charAt(i)-48);
            sum+=n*Math.pow(2,s.length()-1-i);

   
        }
        return sum;
    }
    public static String toHex(int s){//64
        String s2="";
        while (s>1){
            int q=s/16;
            if(q>0){s2+=q;}
            
            s=s%16;
            if (s>9 && s<16){
                s2+=(char)(s+55);

            }
            else{
                s2+=s;
            }
            s=s/16;

        }
        return s2;


    }



    
}
