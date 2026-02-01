public class bubble {
    public static void main(String[] args) {
        int [] marks = {85, 90, 75, 44, 99};

        for (int i=0;i<marks.length;i++){
            for (int j=0;j<marks.length-1-i;){
                if (marks[j]<marks[j+1]){
                    int temp=marks[j];
                    marks[j]=marks[j+1];
                    marks[j+1]=temp;


                }

            }
        }

}
}

    

