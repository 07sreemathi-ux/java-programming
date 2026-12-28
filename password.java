import java.util.Scanner;
public class password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter password : ");
        String pass = sc.nextLine();
        int l = pass.length();
        sc.close();
        if (l < 8){
            throw new IllegalArgumentException("Password must contain atleast 8 charectors");
        }
        System.out.println("Password Accepted");
    }
}
