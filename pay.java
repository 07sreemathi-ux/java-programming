class payment{
    void payy(String mode, double amount){
        System.out.println("Paying : " + amount + " via " + mode);
    }
}
class Upipayment extends payment {
    @Override
    void payy(String mode, double amount){
        System.out.println("Zero free UPI " + mode + " : " + amount);
    }
}
public class pay {
    public static void main(String[] args) {
        payment p = new Upipayment(); // dynamic dispatch
        p.payy("Gpay",1200.50);
    }    
}
