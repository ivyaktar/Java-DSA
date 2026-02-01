class CSEStudent extends Student{
    private static int total;
    private static String [] avcourse={"CSE110", "CSE111", "CSE220", "CSE221"};
    public CSEStudent(String n,int i){
        super(n,i);
        total++;

    }
   public void addLabBasedCourse(String c){
    boolean found = false;
    for (int i = 0; i < avcourse.length; i++) {
        if (avcourse[i].equals(c)) {
            found = true;
            break;
        }    
        
   }
   if (!found ){
    System.out.println("It is not a lab based course!");

   }
   else{
    courses += c + " ";

   }
}

   public static void details(){
    System.out.println("Total CSE Students: "+ total);
    System.out.println("Available Lab Based Courses: " );
    for (int i=0;i< avcourse.length;i++){
        System.out.print(avcourse[i]+" ");
    }
    System.out.println();

   }
}