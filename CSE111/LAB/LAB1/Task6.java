import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("N = ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        int[] temp = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < size; i++) {
            boolean flag = false; 

           
            for (int j = 0; j < size; j++) {
                if (arr[i] == temp[j]) {
                    flag = true; 
                    break;
                }
            }

            
            if (!flag) {
                temp[i] = arr[i]; 
                int c = 1; 

                for (int j = i + 1; j < size; j++) {
                    if (arr[i] == arr[j]) {
                        c++;
                    }
                }

                System.out.println(temp[i] + " - " + c + " times");
            }
        }
    }
}