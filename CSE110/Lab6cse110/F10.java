public class F10 {
    public static void main(String[] args) {
        int [] marks = {85, 90, 75, 44, 99};
        String [] names = {"Bob", "Alice", "Max", "Marry", "Rosy"};
        for (int i=0;i<marks.length;i++){
            for (int j=0;j<marks.length-1-i;j++){
                if (marks[j]>marks[j+1]){
                    int temp=marks[j];
                    marks[j]=marks[j+1];
                    marks[j+1]=temp;

                
                    String temp1=names[j];
                    names[j]=names[j+1];
                    names[j+1]=temp1;

                }
                

            }
        }
        
        for (int i=0;i<marks.length;i++){
            System.out.print(marks[i]+" ");

        }
        System.out.println();
        for (int i=0;i<names.length;i++){
            System.out.print(names[i]+" ");
            
        }
        System.out.println();
        

    }
    
}
/*Without the -1 adjustment, the inner loop would try to 
access beyond the array boundary (marks[j + 1]), causing an error. 
The fix ensures the loop only processes valid indices and avoids exceptions.*/
