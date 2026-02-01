public class selection {
    public static void main(String[] args) {
        int[] arr1 = {30,20,40,11,55,-34,100};

        for (int i=0;i<arr1.length-1;i++){
            int minindex=i;
            for (int j=i+1;i<arr1.length;j++){
                
                    if(arr1[minindex]>arr1[j]){
                    minindex=j;}
                
            }
            int temp=arr1[minindex];
            arr1[minindex]=arr1[i];
            arr1[i]=temp;

        
        }
        System.out.println ("Sorted Array : ");
        for (int i=0;i<arr1.length;i++){
        
            System.out.print(arr1[i]+" ");


        }
    
    }
}