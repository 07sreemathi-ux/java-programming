import java.util.Scanner;
public class gcdhomework {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a :");
        int a = sc.nextInt();
        System.out.print("Enter b :");
        int b = sc.nextInt();
        int lcm =1;
        for(int i = 1; i <= a || i <= b; i++){
            if (a % i == 0 && b % i == 0){
                lcm = i;
            }
        }
        System.out.println("the GCD is :" + lcm);
        sc.close();
    }
}
