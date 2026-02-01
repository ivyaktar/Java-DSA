import java.util.Scanner;
public class basicOfarray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size: " );
        int size=sc.nextInt();
        int [] arr= new int[size];
        for (int i=0;i<size;i++){
            System.out.println("Enter Value: ");
            arr[i]=sc.nextInt();

        }
        //int [] arr2= new int[size];
        for (int i =0; i<size;i++){
            for (int j=i+1; j<size;j++){
                if (arr[i]==arr[j]){
                    arr[j]=0;
                }
            }
        }
        for (int i=0; i<size;i++){
            System.out.print(arr[i]+" ");
        }


        //System.out.print(arr);

        
    }
    
}

