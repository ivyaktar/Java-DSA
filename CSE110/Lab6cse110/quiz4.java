public class quiz4 {
    public static void main(String[] args) {
        int arr1[]={12,13,14};
        int arr2[]={1,2,3,4};
        int merge[]=methodmerge(arr1,arr2);
        for (int i=0;i<merge.length;i++){
            System.out.print(merge[i]+" ");
        }


    }
    public static int[] methodmerge(int[]arr1,int [] arr2){
        int merge[]=new int[arr1.length+arr2.length];
        int len=arr1.length;
        for (int i=0;i<arr1.length;i++){
            merge[i]=arr1[i];

        }
        for (int j=0;j<arr2.length;j++)
        {
            merge[len+j]=arr2[j];
        }
        return merge;




    }
    
}
