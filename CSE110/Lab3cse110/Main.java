class Main{

    public static void main(String[] args) {
        int num=132231 ;
        int mod=0;
        String m = "";
        
        for(int i=num; i>0; i/=10){
            mod=i%10;

            
            m+= mod;
            
        }
        int reversedNum = Integer.parseInt(m);
        if (num==reversedNum){
            System.out.println("Pollindrome");

        }
    }
    
        
}