import java.util.Scanner;
public class bankaccount {
    static long balance;
    static long total = 800000l;
    static void account(String name){
        System.out.println("Enter your name : " + name);
        System.out.println("Enter your account number : " + total);
        System.out.println("Your balance : " + total);
    }
    static void withdraw(long amt){
        balance = total - amt;
        System.out.println("After withdraw : " + balance);
    }
    static void deposit(long amt){
        balance = balance + amt;
        System.out.println("After deposit : " + balance);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name : ");
        String name = sc.nextLine();
        System.out.println("enter withdraw : ");
        int amt = sc.nextInt();
        System.out.println("enter deposit : ");
        int dep = sc.nextInt();
        account(name);
        withdraw(amt);
        deposit(dep);
        sc.close();
    }

    
}
