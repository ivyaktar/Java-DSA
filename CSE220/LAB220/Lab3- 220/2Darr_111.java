public class 2Darr_111 {
    public static void main(String[] args) {
        int [][] a= {{4,5},{2,3}};// [row1][column1]
        int [][] b={{6,3},{4,9}};// [row2][column2]
        int [][] sum = new int [2][2];
        int [][] gun= new int [2][2];// [row1][column2] as col1==row2
        for (int i=0;i<2;i++){
            for (int j=0;j<2;j++){
                sum[i][j]=a[i][j]+b[i][j];
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("multiplication= ");

        for (int i=0;i<2;i++){//i limit <row1 
            for (int j=0;j<2;j++){//j limit <col2 
                gun[i][j]=0;
                for (int k=0;k<2;k++){//k limit<col1
                    gun[i][j]+=a[i][k]*b[k][j];
                    System.out.print(gun[i][j]+" ");

                }
                System.out.println();


            }

        }
        
    }
    
}

//sirr er class code
public static int[][] createMatrix(int row, int col) {
    Scanner sc = new Scanner(System.in);
    int[][] matrix = new int[row][col];
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < col; j++) {
            matrix[i][j] = sc.nextInt();
        }
    }
    return matrix;
}
public static void printMatrix(int[][] matrix) {
    System.out.println("Matrix:");
    for (int i = 0; i < matrix.length; i++) {
        for (int j = 0; j < matrix[0].length; j++) {
            if (j == 0) {
                System.out.print(matrix[i][j]);
            } else {
                System.out.print(" " + matrix[i][j]);
            }
        }
        System.out.println();
    }
}
public static int[][] multiplication(int[][] A, int[][] B) {
    int row = A.length;
    int col = B[0].length;
    int[][] C = new int[row][col];
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < col; j++) {
            for (int k = 0; k < A[0].length; k++) {
                C[i][j] += A[i][k] * B[k][j];
            }
        }
    }
    return C;
}