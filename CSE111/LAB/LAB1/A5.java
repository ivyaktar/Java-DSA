import java.util.Scanner;

public class A5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for (int index = 0; index < size; index++) {
            arr[index] = sc.nextInt();
        }
        int i = 0, index2 = size - 1;
        while (i < index2) {
            int temp = arr[i];
            arr[i] = arr[index2];
            arr[index2] = temp;
            i++;
            index2--;
        }
        for (int k = 0; k < size; k++) {
            System.out.print(arr[k] + " ");
        }

    }
}
