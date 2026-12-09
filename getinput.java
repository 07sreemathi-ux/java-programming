import java.util.Scanner;
public class getinput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name : ");
        String name = sc.nextLine();

        System.out.println("Native place : ");
        String place = sc.nextLine();

        System.out.println("Enter your age : ");
        int age = sc.nextInt();

        System.out.println("Enter your marks : ");
        double mark = sc.nextDouble();

        System.out.println(name);
        System.out.println(age);
        System.out.println(mark);

        System.out.println("Your fav Lnum : ");
        int lnum = sc.nextInt();

        System.out.println("your contact info : ");
        Long number = sc.nextLong();


        System.out.println(lnum);
        System.out.println(number);
        System.out.println(place);
        sc.close();
    }
}
