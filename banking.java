import java.util.Scanner;
public class banking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num from 1 - 4 :");
        int num = sc.nextInt();
        double total_amount = 785475.89;

        switch (num){
            case 1:
                System.out.println("Deposit");
                double deposit = sc.nextDouble();
                total_amount+=deposit;
                System.out.println("Bank blance : " + total_amount);
                break;
            case 2:
                System.out.println("Withdraw");
                double Withdraw = sc.nextDouble();
                total_amount-=Withdraw;
                System.out.println("Bank blance : " + total_amount);
                break;
            case 3:
                System.out.println("check balence");
                System.out.println("Bank blance : " + total_amount);
                break;
            case 4:
                System.out.println("Transfer");
                double transfer = sc.nextDouble();
                total_amount-=transfer;
                System.out.println("Bank blance : " + total_amount);
                break;
            default :
                System.out.println("Enter valid number");
        }
        sc.close();
    }
}
