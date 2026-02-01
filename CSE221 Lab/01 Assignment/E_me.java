/*E. Reverse Sorting
time limit per test2 seconds
memory limit per test256 megabytes
Forbidden Keywords for the Quiz: sort, open, file, creat(, fstream, thread, process, system(, exec(

You are given an array 𝐴 of 𝐍 integers. Your task is to sort the array in non-decreasing order using only a specific type of operation:

In one operation, you may select any subarray of length exactly 3 and reverse it. In other words, you choose some 1≤𝑖,𝑗≤𝑁 such that 𝑗−𝑖+1=3 and reverse A[i...j].
You can apply this operation as many times as you like (or not at all). Your goal is to determine whether it is possible to sort the array using only this operation. If it is possible, you have to print the operations too. Look at the output format for a better understanding.

Input
The first line contains an integer 𝑁 (1≤𝑁≤1000). The second line contains 𝑁 integers 𝐴𝑖 (1≤𝑆𝑖≤105).

Output
If it is not possible to make the array non-decreasing, print NO. Otherwise print YES. If your answer is YES, you have to output the number of moves you needed, let it be 𝑀. Then the next 𝑀 lines will contain pairs of (𝑖,𝑗) representing a valid operation. Make sure your moves are valid, and those moves make the array 𝐴 non-decreasing.

NOTE: If you don't understand the output format properly, look at the sample input-output and explanation.

Examples
inputCopy
4
2 3 1 1
outputCopy
YES
2
1 3
2 4
inputCopy
6
2 5 5 1 5 5
outputCopy
NO
inputCopy
1
2
outputCopy
YES
0
inputCopy
2
6 6
outputCopy
YES
0
Note
For the Sample Input, one way to sort the array [2,3,1,1] using only the allowed operation:

Choose indices (1,3) and reverse the subarray [2,3,1] which becomes [1,3,2]. So the resulting array: [1,3,2,1]
Choose indices (2,4) and reverse subarray [3,2,1] which becomes [1,2,3]. So the resulting array: [1,1,2,3]
 */
package done;
import java.util.*;
public class E_me {
    public static void main(String [] args){
        Scanner sc=new Scanner (System.in);
        int N=sc.nextInt();
        int arr[]=new int[N];
        for (int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }

        boolean swapped=true;
        int mv[]=new int[N*N];
        int count=0;

        while(swapped){
            swapped=false;

            int i=0; 

        while(i<N-2 ){
            if(arr[i]>arr[i+2]) {
                int temp=arr[i];
                arr[i]=arr[i+2];
                arr[i+2]=temp;
                swapped=true;
                mv[i]=i+1;
                count++;
            }
            
            
         i++; 
        }

        }

        boolean flag=true;
            for (int k=0;k<N-1;k++){
                flag=false;
                if (arr[k]<=arr[k+1]) flag=true;
                else {System.out.println("NO"); break;}
            } 
            if (flag) {System.out.println("YES\n"+count);
            for (int k=0;k<count;k++){
            System.out.println(mv[k]+" " + (mv[k]+2));}

              }



}}
