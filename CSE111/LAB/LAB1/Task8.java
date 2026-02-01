import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("row = ");
        int row=sc.nextInt();
        System.out.print("column = ");
        int col=sc.nextInt();
        int [][] mat= new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

            mat[i][j] = sc.nextInt();}
        }
        System.out.println("2D Array:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println(); 
        }     
        int[] arr = new int[row * col];
        int index = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[index] = mat[i][j];
                index++;
            }
        }

        System.out.println("1D Array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }  

        
    } 

}


    

