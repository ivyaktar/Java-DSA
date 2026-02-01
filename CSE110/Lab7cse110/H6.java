//task 7
public class H6 {
    public static void main(String[] args) {

        int arr[] = {6, 13, 28, 17, 3, 9, 11, 23, 10, 29, 12, 7};
        for (int i=0;i<arr.length;i++){
            int num=arr[i];
            int div=0;
            for (int j=1;j<=num;j++){
                if(num%j==0){
                    div++;
                    
                }
            }
            if (div==2){
                System.out.println(i+": "+ num);
            }


        }
        for (int i=0;i<arr.length;i++){
            int num=arr[i];
           
            int sum=0;
            for (int j=1;j<num;j++){
                if(num%j==0){
                    
                    sum+=j;
                }
            }
            if (sum==num){
                System.out.println(i+": "+ num);
            }
            

        }
        
    }
}
