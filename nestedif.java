import java.util.Scanner;
public class nestedif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark : ");
        double mark = sc.nextDouble();

        if (mark>=35){
            System.out.println("Pass");
            if (mark>=90){
                System.out.println("Distinction");
            }
            else{
                System.out.println("Not a Distinction");
            }
        }
        else{
            System.out.println("Fail,try again");
        }
        sc.close();
    }
}
