
import java.util.*;

public class A{
    public static long inc = 0;
    public static void main(String args[]){
    Scanner sc = new Scanner (System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        for (int i=0;i<size;i++){
            arr[i]= sc.nextInt();
        }
        int [] arr2= mergeSort(arr);

        System.out.println(inc);

        /*Inside the same class, mergeSort(arr); and ClassName.mergeSort(arr); both work,
        but only if the class name is indeed ClassName. 1. Static methods belong to the class, not to any object.
That means you don’t need to create an object to call them.
So inside the same class, you can call a static method directly by name, like this:
 */     for (int i=0;i<arr2.length;i++){
    System.out.print(arr2[i]+" ");

 }

    }

    static int [] merge(int[]l,int [] r){
         int []n=new int[l.length+r.length];

         int i=0;
         int j=0;
         int k=0;
         while (i<l.length && j<r.length){
            if (l[i] <= r[j]) {
                n[k]=l[i];
                i++;
         }
         else{
            n[k]=r[j];
            j++;
            inc+=l.length-i;//as i agai nai same jaigai ase so each i er jonno rest of r compare.

         }
         k++;
        }

         // it may be possible that one of the arrays is not complete
        // copy the remaining elements
        while (i < l.length) {
            n[k] = l[i];
            i++;
            k++;
        }

        while (j < r.length) {
            n[k] = r[j];
            j++;
            k++;
        }

        return n;
}


    static int[] mergeSort(int[] arr) {

        if (arr.length==1){
            return arr;//where called
        }

        int mid=arr.length/2; // floor division whole integer;
        int [] l=mergeSort(Arrays.copyOfRange(arr,0,mid));
        int [] r =mergeSort(Arrays.copyOfRange(arr,mid,arr.length));
        
        return merge(l, r);


}

}

