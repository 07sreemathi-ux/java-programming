import java.util.Scanner;
public class skipmulof5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        int n = sc.nextInt();
        for(int i = 1; i <= n; i++){
            if (i%5==0){
                continue;
            }
            else{
                System.out.println(i);
            }    
        }
        sc.close();
    }
}
