


/*G. Sorting Again??
time limit per test1 second
memory limit per test256 megabytes
Forbidden Keywords for the Quiz: sort, open, file, creat(, fstream, thread, process, system(, exec(

Suppose you are given a task to rank the students. You have gotten the marks and ID of the students. Now your task is to rank the students based on their marks using a sorting algorithm. If two or more students get the same mark, then students with the lower ID will get prioritized. See the input and output for a better understanding.

However, you have to keep in mind that your sorting algorithms perform the minimum number of swapping operations.

Input
The first line contains an integer 𝑇 (1≤𝑇≤100) denoting the number of test cases.

For each test case:

The first line contains an integer 𝑁 (1≤𝑁≤1000).

The second line contains 𝑁 distinct integers 𝑆𝑖 (1≤𝑆𝑖≤1000), where 𝑆𝑖 denotes the student ID.

The third line contains 𝑁 integers 𝑆𝑚 (1≤𝑆𝑚≤1000), where 𝑆𝑚 denotes the obtained mark of the corresponding student.

Note: It is guaranteed that all student IDs are unique.

Output
For each test case, the output must contain a number 𝑋 which denotes the number of minimum swaps. The rest of the 𝑁 lines will contain the Student ID and obtained marks sorted based on the instruction above. See the sample output for a better understanding.

Important Note: Since you are asked to minimize the number of swaps, if your number of swaps doesn't match with the judge's answer, your solution will be considered incorrect.

TO CHANGE: Look at the first testcase of the sample input. It can be shown that this can be sorted with only 4 swaps. It can also be shown that it is not possible to sort this in less than 4 swaps.

Example
inputCopy
2
7
7 4 9 3 2 5 1
40 50 50 20 10 10 10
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
ID: 3 Mark: 10

 */
package done;
import java.util.*;

public class G_me {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
for (int i = 0; i < T; i++) {

            int N = sc.nextInt();
            int id[] = new int[N];
            int marks[] = new int[N];

            for (int j = 0; j < N; j++) {
                id[j] = sc.nextInt();     // FIXED (was id[i])
            }
            for (int j = 0; j < N; j++) {
                marks[j] = sc.nextInt();  // FIXED (reading marks separately) // NEED TO ALWAYS TAKE TWO SEPARATE LOOP FOR SEPARATE ARRAY INPUT
            }

            int count = 0;

            // your selection sort logic
            for (int k = 0; k < N - 1; k++) {

                int max = k;

                for (int j = k + 1; j < N; j++) {
                    if (marks[j] > marks[max]) {
                        max = j;
                    } 
                    else if (marks[j] == marks[max]) {
                        if (id[j] < id[max]) {
                            max = j;
                        }
                    }
                }

                // swap marks
                int temp = marks[k];
                marks[k] = marks[max];
                marks[max] = temp;

                // swap ids
                int t = id[k];
                id[k] = id[max];
                id[max] = t;

                count++;
            }

            // OUTPUT FORMAT FIXED
            System.out.println("Minimum swaps: " + count);
            for (int a = 0; a < N; a++) {
                System.out.println("ID: " + id[a] + " Mark: " + marks[a]);
            }
        }
    }
}
