//Task 02: Decryption Process
class Task2{

    //Complete this method so that it gives the Expected Output
    public static Integer[] decryptMatrix( Integer[][] matrix ){
        Integer sum=0;
        Integer sub=0;
        Integer [] arr= new Integer[matrix[0].length];
        Integer [] newarr= new Integer[matrix[0].length-1];

        for (int j=0;j<matrix[0].length;j++){
            sum=0;
            for (int i=0;i<matrix.length;i++){
                sum+=matrix[i][j];
            }
            arr[j]=sum;
        }
        for (int i=0;i<arr.length-1;i++){

            sub=arr[i+1]-arr[i];
            newarr[i]=sub;
            

        }
        return newarr;


       

    }

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[][] matrix = {
            {1,3,1},
            {6,4,2},
            {5,1,7},
            {9,3,3},
            {8,5,4}
        };
        System.out.println("Given Matrix: ");
        Arr.print2D(matrix);
        System.out.println("\nExpected Output:\n[ -13 1 ]");
        Integer[] returned_val_1 = decryptMatrix( matrix );
        System.out.print("\nYour Output:\n");
        Arr.print(returned_val_1);

    }
}