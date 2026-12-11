public class diamondpattern {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++){
            for (int k = 1; k <= 5-i; k++){
                    System.out.print(" ");
            }
            for (int j = 1; j <= 2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int n = 4; n >= 1; n--){
            for (int k = 1; k <= 5-n; k++){
                    System.out.print(" ");
            }
            for (int m = 1; m <= 2*n-1; m++){
                System.out.print("*");
            }
            System.out.println();
        }   
    }
}
