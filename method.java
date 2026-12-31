public class method {
    public static <T> void display(T value){
        System.out.println("Value : " + value);
    }
    public static void main(String[] args) {
        display("namu");
        display( 87);
        display( 77.77);
        display("a");
    }
}