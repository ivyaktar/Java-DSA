public class AdvancedCodeExample {
    public static void main(String[] args) {
        long employeeId = 9123456789L;

        // Extract year (first 2 digits)
        int year = (int)(employeeId / Math.pow(10, 8));
        
        // Extract department (next 3 digits)
        int department = (int)(employeeId / Math.pow(10, 5)) % 1000;
        
        // Extract unique employee number (last 5 digits)
        int uniqueNumber = (int)(employeeId % Math.pow(10, 5));

        System.out.println("Year: " + year);
        System.out.println("Department: " + department);
        System.out.println("Unique Employee Number: " + uniqueNumber);
    }
}
    
