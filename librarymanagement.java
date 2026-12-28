import java.util.Scanner;

class Library {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String book;
        int choice;

        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");

        System.out.print("Enter Book Name: ");
        book = sc.nextLine();

        System.out.println("\n1. Issue Book");
        System.out.println("2. Return Book");
        System.out.println("3. Display Book");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println(book + " Book Issued Successfully");
                break;

            case 2:
                System.out.println(book + " Book Returned Successfully");
                break;

            case 3:
                System.out.println("Book Name: " + book);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}