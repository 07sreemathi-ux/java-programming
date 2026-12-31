import java.util.function.BiFunction;
public class lamadd {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> add = (a,b) -> a+b;
        int result = add.apply(10,60);
        System.out.println("SUM : " + result );
    }
}
