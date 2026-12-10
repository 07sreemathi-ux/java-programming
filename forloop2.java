import java.util.Scanner;
public class forloop2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter factorial number : ");
        int fact = sc.nextInt();
        int finalfact = 1;
        for (int i = 1 ; i <= fact ; i++){
            finalfact*=i;
        }
        System.out.println(finalfact);
        sc.close();
    }
}
