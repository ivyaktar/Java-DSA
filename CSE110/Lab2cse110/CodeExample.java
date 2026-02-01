public class CodeExample {
    public static void main(String[] args) {
        int employeeId = 567894321;
        int year = employeeId / 1000000;
        
        // Calculate the department code by dividing with a power of 10
        double deptCode = employeeId / Math.pow(10, 4); // Result will be in double
        int department = (int)deptCode % 10; // Extracts the department code as an integer
        
        System.out.println("Year: " + year);
        System.out.println("Department Code: " + department);
    }
}
