import java.util.Scanner;
abstract class payonline {
    String paytype;
    payonline(String paytype){
        this.paytype = paytype;
    }
    abstract void payingamt();
}
class upi extends payonline{
    upi(){
        super("UPI PAYMENT");
    }
    void payingamt(){
        System.out.println("Paying " + amt);
        System.out.println("UPI Payment successful");
    }
}
class card extends payonline{
    card(){
        super("CARD PAYMENT");
    }
    void payingamt(){
        System.out.println("Paying " + amt);
        System.out.println("Card Payment Successful");
    }
}
class netbanking extends payonline{
    netbanking(){
        super("CARD PAYMENT");
    }
    void payingamt(){
        System.out.println("Paying " + amt);
        System.out.println("Net Banking Payment Successful");
    }
}
public class onlinepayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        upi p1 = new upi();
        card c1 = new card();
        netbanking n1 = new netbanking();

        p1 = sc.nextDouble();
        c1 = sc.nextDouble();
        n1 = sc
    }
}
