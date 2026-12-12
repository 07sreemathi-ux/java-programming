import java.util.Scanner;
public class getinputarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size : ");
        int num = sc.nextInt();
        int[] array = new int[num];

        System.out.println("Enter " + num + " numbers");

        for (int i = 0; i < num; i++){
            array[i] = sc.nextInt();
        }
        System.out.println("Array elements are :");
        for (int i = 0; i < array.length; i++){
            System.out.print(array[i]);
        }
        sc.close();
    }
}
