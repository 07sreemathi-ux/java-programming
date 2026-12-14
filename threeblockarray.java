import java.util.Scanner;
public class threeblockarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter block : ");
        int block = sc.nextInt();
        System.out.print("Enter rows : ");
        int rows = sc.nextInt();
        System.out.print("Enter columns : ");
        int columns = sc.nextInt();

        int arr[][][] = new int[block][rows][columns];

        for ( int i = 0; i < 3; i++){
            for (int j = 0; j < 2; j++){
                for ( int k = 0; k < 2; k++){
                    arr[i][j][k] = sc.nextInt();
                }
                System.out.println();
            }
            System.out.println("Block : " + i);
            System.out.println();
        }
        for ( int i = 0; i < 3; i++){
            for (int j = 0; j < 2; j++){
                for ( int k = 0; k < 2; k++){    
                    System.out.print(arr[i][j][k]);
                }
                System.out.println();
            }
            System.out.println("Block : " + i);
            System.out.println();
        }
        sc.close();
    }
}
