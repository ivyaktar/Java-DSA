public class B7{
    public static void main(String[] args) {
        int id= 20201307;
        int yr= (int)(id/Math.pow(10,6));
        int s= (int)(id/Math.pow(10,5));
        //int s= id/100000;
        int session=s%10;
        if (session==1){
            String a="Spring";
            System.out.println("Student Joined BRAC in "+a+" "+yr);
        }
        else if (session==2){
            String b="Fall";
            System.out.println("Student Joined BRAC in "+b+" "+yr);
        
        }
        else if (session==3){
            String c="Summer";
            System.out.println("Student Joined BRAC in "+c+" "+yr);
        
        }
        
        
    }
}