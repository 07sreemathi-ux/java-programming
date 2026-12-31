import java.util.function.BiFunction;
import java.util.*;
public class lammul {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> product = (n1,n2) -> n1*n2;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num 1 :");
        int n1 = sc.nextInt();
        System.out.println("Enter num 2 :");
        int n2 = sc.nextInt();
        System.out.println(product.apply(n1, n2));
        sc.close();
    }
}
