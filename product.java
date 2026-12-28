import java.util.Scanner;
public class product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter quantity : ");
        int Q = sc.nextInt();
        int amt = 100;
        sc.close();
        if (Q <= 0){
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        int total = Q*amt; 
        System.out.println("Balance after withdrawal : " + total);
    }
}
