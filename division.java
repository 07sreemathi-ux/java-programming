import java.util.Scanner;
public class division {
        static void divide(double a, double b) throws ArithmeticException{
            if(b==0){
                System.out.println("the divider should not be 0");
            }
            double result = a/b;
            System.out.println(result);
            System.out.println("Division successful");
        }
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A : ");
        double a = sc.nextInt();
        System.out.println("Enter B : ");
        double b = sc.nextInt();
        try{
            divide(a,b);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
