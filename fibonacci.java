import java.util.Scanner;
public class fibonacci {
    static int fibo(int n ){
        int a = 0;
        int b = 1;
        if ( n < 0){
            return 0;
        }
        if (n ==  1){
            return 1;
        }
        for ( int i = 2; i <= n; i++){
            int temp = a + b;
            a = b;
            b = temp;
            System.out.println(b);
        }
        return b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number : ");
        int num = sc.nextInt();
        System.out.println(fibo(num));
        sc.close();
    }
}