// Task 04: Matrix Compression
class Task4{

    public static Integer[][] compressMatrix( Integer[][] matrix ){

        
        Integer [][] newarr= new Integer[(matrix.length/2)][(matrix[0].length/2)];
        int k=0;
        while (k<newarr.length){
            int l=0;
            int i=0;
            while (i<matrix.length){
                int j=0;
                while (j<matrix[0].length){
                    int sum = matrix[i][j] + matrix[i][j + 1] + matrix[i + 1][j] + matrix[i + 1][j + 1];
                    newarr[k][l]=sum;
                    l++;       
                    j+=2;
                }
                    k++;
                    l=0;
                    i+=2;        
            }
            
        }
            return newarr;

    }

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[][] matrix = {
            { 1 , 2 , 3 , 4 },
            { 5 , 6 , 7 , 8 },
            { 1 , 3 , 5 , 2 },
            {-2 , 0 , 6 ,-3 }
        };
        System.out.println("Given Matrix: ");
        Arr.print2D(matrix);
        
        System.out.println("\nExpected Output:");
        System.out.print("| 14 | 22 |\n| 2  | 10 |\n");
        
        System.out.print("\nYour Output:\n");
        Integer[][] returnedArray = compressMatrix( matrix );
        Arr.print2D( returnedArray );
    }
}