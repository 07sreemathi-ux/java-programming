import java.util.Scanner;
public class fruitsclass {
    String fruit;
    static void fruits(){
        System.out.println("I like fruits");
    }
    void fruitname(){
        System.out.println("I like " + fruit);
    }
    public static void main(String[] args) {
        fruitsclass.fruits();

        fruitsclass f1 = new fruitsclass();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter fruit : ");
        f1.fruit = sc.nextLine();
        f1.fruitname();
        sc.close();
    }
}
