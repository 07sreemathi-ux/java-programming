public class multipleerror1 {
    public static void main(String[] args) {
        int[] number = {10,20,30};
        try{
            int result = 10/2;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("can't divide by zero");
        }
        try{
            System.out.println(number[5]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");
        }
        System.out.println("Program comleted");
    }
}
