public class B2 {
    public static void main(String[] args) {
        String grade=" ";
        int num=9;
        if (num>=90 && num<=100){
            grade="A";
        }
        else if (num>=85 && num<=89){
            grade="A-";
    
        }
        else if (num>=70 && num<=84){
            grade="B";
        }
        else if (num>=57 && num<=69){
            grade="C";

        }
        else if (num>=50 && num<=56){
            grade="D";
        }
        else{
            grade="F";
        }
        System.out.println("Your grade is " +grade);
        
    }
    
}
