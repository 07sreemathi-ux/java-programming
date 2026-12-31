import java.util.function.Function;
public class lamsquare {
    public static void main(String[] args) {
        Function<Integer,Integer> x = number -> {
            int square = number*number;
            return square;
        };
        int result = x.apply(7);
        System.out.println("Square : " + result);
    }
}
