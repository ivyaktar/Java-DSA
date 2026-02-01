import java.util.Scanner;

public class WRMTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WRM wrm = new WRM();
        System.out.println("** Welcome to Waiting Room Management System **");

        while (true) {
            System.out.println("\nOptions:");
            System.out.println("1. Register Patient");
            System.out.println("2. Serve Patient");
            System.out.println("3. Show All Patients");
            System.out.println("4. Can Doctor Go Home?");
            System.out.println("5. Cancel All Appointments");
            System.out.println("6. Reverse The Line");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int num = scanner.nextInt();
                scanner.nextLine(); 
                System.out.print("Enter Name: ");
                String naam = scanner.nextLine();
                System.out.print("Enter Age: ");
                int yrs = scanner.nextInt();
                scanner.nextLine(); 
                System.out.print("Enter Blood Group: ");
                String bg = scanner.nextLine();
                wrm.registerPatient(num, naam, yrs, bg);
            } else if (choice == 2) {
                wrm.servePatient();
            } else if (choice == 3) {
                wrm.showAllPatient();
            } else if (choice == 4) {
                if (wrm.canDoctorGoHome()) {
                    System.out.println("Yes, the doctor can go home.");
                } else {
                    System.out.println("No, patients are waiting.");
                }
            } else if (choice == 5) {
                wrm.cancelAll();
            } else if (choice == 6) {
                wrm.reverseTheLine();
            } else if (choice == 7) {
                System.out.println("Exiting the system. Goodbye!");
                return; 
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
    }
}