public class C11 {
    public static void main(String[] args) {
        int num=7546;
        int count=0;
        for (int i=num;i>0;i=i/10){ //i>=0 e num=0 hoile it will be 0/10 which remain 0.it become infinite
            count+=1;
            

        }
        System.out.println("Total digits = "+count);
    }
    
}

/*public class Main
{
    public static void main(String[] args) {
        int num=7546;
        int count=0;
        while(num>0){
            num=num/10;
            count+=1;
        }   
        System.out.println(count);
    }
    
}*/