import java.util.Scanner;

public class multiplicationarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows of 1st matrix :");
        int r1 = sc.nextInt();
        System.out.print("Enter columns of 1st matrix :");
        int c1 = sc.nextInt();
        System.out.print("Enter rows of 2st matrix :");
        int r2 = sc.nextInt();
        System.out.print("Enter columns of 2st matrix :");
        int c2 = sc.nextInt();

        if (c1 != r2){
            System.out.println("Matrix multiplication is not possible");
        }
        else{
            int[][] a = new int[r1][c1];
            int[][] b = new int[r2][c2];
            int[][] c = new int[r1][c2];

            System.out.println("A Block");
            for (int i = 0; i < r1; i++){
                for (int j = 0; j < c1; j++){
                    a[i][j] = sc.nextInt();
                }
            }
            System.out.println("B Block");
            for (int i = 0; i < r2; i++){
                for (int j = 0; j < c2; j++){
                    b[i][j] = sc.nextInt();
                }
            }
            for (int i = 0; i < r1; i++){
                for (int j = 0; j < c2; j++){
                    c[i][j] = 0;
                    for (int k = 0; k < c1; k++){
                        c[i][j] += a[i][k] * b[k][j];
                    }
                }
            }

            System.out.println("Matrix multiplication result :");
            for (int i = 0; i < r1; i++){
                for (int j = 0; j < c2; j++){
                    System.out.print(c[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();
    }
}
