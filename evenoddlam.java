import java.util.function.Consumer;
import java.util.*;
public class evenoddlam {
    public static void main(String[] args) {
        Consumer<Integer> num = a ->{
            if (a%2 == 0){
                System.out.print(a + " is even:");
            }
            else{
                System.out.println(a + " is odd");
            }
        };
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number : ");
        int a = sc.nextInt();
        num.accept(a);
        sc.close();
    }
}
