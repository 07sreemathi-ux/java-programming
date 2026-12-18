import java.util.Random;
import java.util.Scanner;
public class game {
    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();
    static int getcomplexchoice() {
        return random.nextInt(3) + 1;
    }
    static void displaychoice(int player, int computer) {
        String p = "";
        String c = "";
        if (player == 1){
            p = "Rock";
        }
        else if (player == 2){
            p = "Paper";
        }
        else {
            p = "Sissor";
        }
        if (computer == 1){
            c = "Rock";

        }
        else if (computer == 2){
            c = "Paper";
        }
        else{
            c = "Sissors";
        }
        System.out.println("Player choice: " + p);
        System.out.println("Computer choice: " + c);
    }
    static void checkwinner(int player, int computer) {
        if (player == computer) {
            System.out.println("Match Draw!");
        }
        else if(player==1 && computer ==3 || player==2 && computer ==1 || player==3 && computer ==2 ){
            System.out.println("Player wins");
        }
        else{
            System.out.println("Computer wins");
        }
    }
    static void strtgamr(){
        int player , computer;
        System.out.println("ROCK PAPER SISSOR");
        System.out.println();
    }
}
