package done;
/*F. An Ancient Sorting Algorithm
time limit per test1 second
memory limit per test256 megabytes
Forbidden Keywords for the Quiz: sort, open, file, creat(, fstream, thread, process, system(, exec(

You are given an array of 𝑁 integers. You have to sort the array in non-decreasing order using a custom sorting algorithm with the following constraint:

You may only swap adjacent elements with the same parity (i.e., both even or both odd)
Sort the array in non-decreasing order until no more such swaps are possible and print the final array.

Input
The first line contains a single integer 𝑁 (1≤𝑁≤1000) — the number of elements in the array.

The second line contains N integers separated by spaces 𝑎1,𝑎2,𝑎3…𝑎𝑛 (1≤𝑎𝑖≤106) — the elements of the array.

Output
Print the final array after sorting the array in non-decreasing order until no more such swaps are possible.

Examples
inputCopy
7
4 2 4 7 1 6 1
outputCopy
2 4 4 1 7 6 1 
inputCopy
5
3 5 9 7 1
outputCopy
1 3 5 7 9 
inputCopy
14
4 8 2 9 1 5 4 6 8 1 7 13 11 8
outputCopy
2 4 8 1 5 9 4 6 8 1 7 11 13 8 
inputCopy
1
221
outputCopy
221 
 */
import java.util.*;

public class  F_me {
    public static void main(String args []){
        Scanner sc= new Scanner (System.in);
        int N= sc.nextInt();
        int arr[]= new int[N];
        for (int i=0;i<N;i++){
            arr[i]=sc.nextInt();


        }

        boolean swapped;
        for (int i=0;i<N;i++){
            swapped =false;
            for (int j=0;j<N-i-1;j++){
                if (arr[j]>arr[j+1] && ((arr[j]%2==0 && arr[j+1]%2==0) ||(arr[j]%2==1 && arr[j+1]%2==1) )){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swapped=true;
                }
            }
            if (!swapped) break;

        }


        System.out.println(Arrays.toString(arr));
        
        
    }
    
}
