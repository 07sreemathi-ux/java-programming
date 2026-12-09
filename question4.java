import java.util.Scanner;
public class question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter citizenship : ");
        String citizenship = sc.nextLine();

        if (age>=18){
            System.out.println("You are 18 and above");
            if ("India".equals(citizenship)){
                System.out.println("You are Indian and above 18 , so you can vote");
            }
            else{
                System.out.println("You are not an Indian");
            }
        }
        else{
            System.out.println("You are minor");
        }
        sc.close();
    }
}
