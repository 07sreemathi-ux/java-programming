import java.util.Scanner;
public class electricbill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter units : ");
        int unit = sc.nextInt();
        double amt;

        if (unit<=100){
            amt =unit*1.5;
            System.out.println("Your bill :" + amt);
        }
        else if (unit<=200){
            amt =unit*2.5;
            System.out.println("Your bill :" + amt);
        }
        else if (unit<=300){
            amt =unit*4;
            System.out.println("Your bill :" + amt);
        }
        else{
            amt =unit*5;
            System.out.println("Your bill :" + amt);
        }
        sc.close();
    }
}
