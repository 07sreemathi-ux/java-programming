import java.util.Scanner;
public class qmethod1 {
    String name;
    int roll;
    int mark;
    static void display(){
        System.out.println("Student details : ");
    }
    void student(){
        System.out.println("Student name : " +  name);
        System.out.println("roll number : " + roll);
        System.out.println("Mark : " + mark);
    }
    public static void main(String[] args) {
        qmethod1.display();
        qmethod1 n1 = new qmethod1();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name : ");
        n1.name = sc.nextLine();
        System.out.println("Enter roll number : ");
        n1.roll = sc.nextInt();
        System.out.println("Enter your mark : ");
        n1.mark = sc.nextInt();
        n1.student();
        sc.close();

    }
}
