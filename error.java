public class error {
    public static void main(String[] args) {
        try{
            int a = 10;
            int b = 0;
            int result = a/b;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("can't divide by 0");
        }
        System.out.println("program completed");
    }
}
