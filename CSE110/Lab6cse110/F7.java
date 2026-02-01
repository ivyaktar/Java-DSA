public class F7 {
    public static void main(String[] args) {
        int arr[]={23,100,23,56,100};
        int len=arr.length;
        int c=0;
        int uniq[]=new int[len];
        System.out.println("Input array: ");
        for (int i=0;i<len;i++){
            System.out.print(arr[i]+" ");

        }
        
        for (int i=0;i<len;i++){
            int count=0;
            for (int j=i+1;j<len;j++){
                if (arr[i]==arr[j]){
                    count=1;
                    }
                }
                    
            if (count<1){
                
                uniq[c]=arr[i];
                c++;
            }   
            
        }
        System.out.println("New array: ");
        for (int i=0;i<c;i++){
            System.out.print(uniq[i]+" ");
        } 

    }
}
