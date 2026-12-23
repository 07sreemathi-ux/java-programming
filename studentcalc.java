class calculateotal{
    double total;
    double Marks(int m1 , int m2 , int m3){
        total = m1 + m2 + m3;
        return total;
    }
}
class avg extends calculateotal{
    double Marks(){
        return total/3;
    }
}


public class studentcalc {
    public static void main(String[] args) {
        avg a = new avg();
        System.out.println("total : " + a.Marks(56,78,90));
        System.out.println("Average : " + a.Marks());
    }
}
