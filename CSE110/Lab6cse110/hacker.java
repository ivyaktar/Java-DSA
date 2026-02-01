
public class hacker {
    public static void main(String args[]){
        int arr1[]={5,3,2,72,8,3,5,2,2,90};
        int arr2[]= new int[arr1.length];
        int found=0;
        int c=0;
        for(int i=0;i<arr1.length;i++){
            found=0;
            for(int j=i+1;j<arr1.length;j++){
                if (arr1[i]==arr1[j]){
                    found++;
                    
                }
            }
            if (found==0){
                arr2[c]=arr1[i];
                c++;
               

            }
            
            
        }
            System.out.println("subset ");
            for (int i=0;i<c;i++){
                System.out.print(arr2[i]+" ");
            } 
       



    }
}
