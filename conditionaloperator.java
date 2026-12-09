import java.util.Scanner;
public class conditionaloperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any positive number : ");
        int num = sc.nextInt();

        String result = (num%2==0) ? "Even" : "Odd";
        System.out.println(result);
        sc.close();
    }
}
