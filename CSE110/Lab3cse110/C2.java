public class C2 {
    public static void main(String[] args) {
        int n=9;
        for (int i=2; i<=7;i+=1){
            n=(9*i);
            
            if (i%2!=0){
                n=(-1)*n;
                
            }
            if (n==-63){
                System.out.println(n);        
            }
            else {
                System.out.print(n+",");    


            }
            
            
          
        }    
        
    }
}