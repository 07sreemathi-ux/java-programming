import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a numer : ");
        int num = sc.nextInt();
        int org = num;
        int count = 0;
        int sum = 0;
        int temp = num;
        while (temp > 0){
            count++;
            temp/=10;
        }
        while(num>0){
            int digit = num % 10;
            sum+= (int) Math.pow(digit, count);
            num/=10;
        }
        System.out.println(sum);
        if (sum==org){
            System.out.println("Is a armstrong number");
        }
        else{
            System.out.println("Not a armstrong");
        }
        sc.close();
    }
}
