import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("N = ");
        int size = sc.nextInt();

        double[] arr = new double[size];

        System.out.println("Please enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextDouble();
        }

        int c = 0; 
        int remove = 0; 

        System.out.print("New Array: ");
        for (int i = 0; i < size; i++) {

            if (i + 1 < size && arr[i] != arr[i + 1]) {
                System.out.print(arr[i] + " ");
                c++;
            } else if (i + 1 == size) { 
                System.out.print(arr[i] + " ");
                c++;
            } 
        
        }
        remove=size-c;

        System.out.println();
        System.out.println("Removed elements: " + remove);
    }
}