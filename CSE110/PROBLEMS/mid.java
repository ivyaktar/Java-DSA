public class mid{
    public static void main(String[] args) {
        int num=76495378;
        int sum=0;
        boolean checksum=false;
        int c=0;
        int powten=1;
        int r=0;
        String newd="";
        for (int i=num; i>0; i=i/10){
            c+=1;
            powten*=10;
        }
        int newnum=num;
        
        for (int j=1; j<=c; j++){
            int m=newnum%100;
            int a=m/10;
            int b=m%10;
            sum=(a+b)%10;
            newnum=newnum/100;
            newd= String.valueOf(newnum)+String.valueOf(sum);
            newnum=Integer.valueOf(newd);
            
            
        }
        System.out.println(newnum);
        if (newnum%2==0){
            System.out.println("checksum is even");
            checksum=true;
            
        }
        else {
            System.out.println("checksum is odd");
            checksum=false;
            
        }
        //num=num;

        for (int k=1;k<=c;k++){
            powten/=10;
            r=num/powten;
            num=num%powten;
            
        
            if (r%2==0 && checksum==true){
                System.out.print(r+",");
            }
            else if (r%2!=0 && checksum==false){
                System.out.print(r+",");
                
            }
            if (num%10==0){
                System.out.println(r);}
            
        }              
    }
}