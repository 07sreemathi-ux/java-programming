import java.util.Scanner;
public class divmultiplemethod {
    static int div(int a , int b){
        return a / b;
    } 
    static int div(int a , int b, int c){
        return (a + b) / c;
    } 
    static double div(double d , double e){
        return d / e;
    }  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a : ");
        int a = sc.nextInt();
        System.out.println("Enter b : ");
        int b = sc.nextInt();
        System.out.println("Enter c : ");
        int c = sc.nextInt();
        System.out.println("Enter d : ");
        double d = sc.nextInt();
        System.out.println("Enter e : ");
        double e = sc.nextInt();
        if ( c > 0 && b > 0 && e > 0){
            System.out.print(div(a,b,c));
            System.out.print(div(a,b));
            System.out.print(div(d,e));
        }
        else{
            System.out.println("C or B can't be 0 , try positive numbers");
        }
        sc.close();
    }
    
}
