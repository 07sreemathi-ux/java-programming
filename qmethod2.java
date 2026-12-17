import java.util.Scanner;
public class qmethod2 {
    static void even(int a){
        if(a % 2 == 0){
            System.out.println(a + " is even");
        }
        else{
            System.out.println(a + " is odd");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number : ");
        int num = sc.nextInt();
        even(num);
        sc.close();
    }
}
