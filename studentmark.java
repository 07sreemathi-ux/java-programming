import java.util.Scanner;
class InvalidMarkException extends Exception{
    InvalidMarkException(String message){
        super(message);
    }
}
public class studentmark {
    static void checkMark(int mark) throws InvalidMarkException{
        if (mark < 0 || mark > 100){
            throw new InvalidMarkException("Enter a valid mark ");
        }
        if(mark >= 40){
            System.out.println("passed");
        }
        if(mark < 40){
            System.out.println("failed");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark : ");
        int mark = sc.nextInt();
        sc.close();
        try{
            checkMark(mark);
        }
        catch(InvalidMarkException e){
            System.out.println(e.getMessage());
        }
    }
}
