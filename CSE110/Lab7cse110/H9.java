public class H9{
    public static void main(String[] args) {
        char[] studentGrades = new char[]{'A', 'A', 'A', 'B', 'C', 'U', 'Z'};
        int[] studentScores = new int[7];
        getScores(studentGrades,studentScores);

        
    }
    public static void getScores(char a[],int num[]){
        for (int i=0;i<a.length;i++){
            if (a[i]=='A'){
                num[i]=100;
            }
            if (a[i]=='B'){
                num[i]=90;
            }
            if (a[i]=='C'){
                num[i]=70;
            }

        }
        for (int i=0;i<num.length;i++){
            System.out.println(num[i]);
        }

    }
    
}