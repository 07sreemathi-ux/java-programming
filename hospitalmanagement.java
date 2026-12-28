import java.util.Scanner;
class Hospital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name, disease;
        int age, choice;
        
        System.out.println("===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.print("Enter Patient Name: ");
        name = sc.nextLine();

        System.out.print("Enter Patient Age: ");
        age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        disease = sc.nextLine();

        System.out.println("\n===== PATIENT DETAILS =====");
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + age);
        System.out.println("Disease: " + disease);

        System.out.println("\n1. General Checkup");
        System.out.println("2. Blood Test");
        System.out.println("3. X-Ray");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("General Checkup Selected");
                break;

            case 2:
                System.out.println("Blood Test Selected");
                break;

            case 3:
                System.out.println("X-Ray Selected");
                break;

            default:
                System.out.println("Invalid Choice");
        }
        System.out.println("\nPatient Registered Successfully!");
        sc.close();
    }
}