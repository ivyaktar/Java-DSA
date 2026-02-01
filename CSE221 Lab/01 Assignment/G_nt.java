/* INPUT 
2 test 
7 SIZE
7 4 9 3 2 5 1 arr[i] stdnt ID
40 50 50 20 10 10 10 MARKS arr
3
1 2 3
40 59 10
outputCopy
Minimum swaps: 4
ID: 4 Mark: 50
ID: 9 Mark: 50
ID: 7 Mark: 40
ID: 3 Mark: 20
ID: 1 Mark: 10
ID: 2 Mark: 10
ID: 5 Mark: 10
Minimum swaps: 1
ID: 2 Mark: 59
ID: 1 Mark: 40
ID: 3 Mark: 10 */

import java.util.*;

public class G {
  public static void main(String []args){
    Scanner sc= new Scanner (System.in);
    int test=sc.nextInt();
    int size=sc.nextInt();
    int [] ids=new int[size];
    int [] marks=new int[size];
    for ( int t=0;t<test;t++){
 

    boolean changed=true;
    int c=0;
    for (int i=0;i<size-1;i++){
        int max=i;
        for (int j=i;j<size-1;j++){
            if (marks[j]>marks[max]){
                max=j;
            }
            if (marks[j]==marks[max]){

            }
        }
        int temp=marks[max];
        marks[max]=marks[i];
        marks[i]=temp;



    }


    
}
  }  
}
