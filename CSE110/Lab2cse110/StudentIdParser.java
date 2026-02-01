public class StudentIdParser {
    public static void main(String[] args) {
        long studentId = 231021234L;

        // Extract year (first 2 digits)
        int year = (int)(studentId / Math.pow(10, 7));
        
        // Extract semester (next 1 digit)
        int semester = (int)(studentId / Math.pow(10, 6)) % 10;
        
        // Extract program code (next 3 digits)
        int programCode = (int)(studentId / Math.pow(10, 3)) % 1000;
        
        // Extract unique student number (last 4 digits)
        int uniqueStudentNumber = (int)(studentId % Math.pow(10, 3));

        System.out.println("Year of Enrollment: " + year);
        System.out.println("Semester: " + semester);
        System.out.println("Program Code: " + programCode);
        System.out.println("Unique Student Number: " + uniqueStudentNumber);
    }
}
