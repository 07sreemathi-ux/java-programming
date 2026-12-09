import java.util.Scanner;
public class question7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount :");
        int amt = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter membership");
        String mem = sc.nextLine();

        if (amt>=5000){
            if (mem=="premium"){
                double discount1 = amt*0.20;
                double disamt1= amt-discount1;
                System.out.println(discount1);
                System.out.println("your amount after discount is : " + disamt1);
            }
            else{
                double discount2 = amt*0.10;
                double disamt2= amt-discount2;
                System.out.println(discount2);
                System.out.println("your amount after discount is : " + disamt2);
            }
            
        }
        else{
            if (amt>=2000){
                double discount3 = amt*0.05;
                double disamt3= amt-discount3;
                System.out.println(discount3);
                System.out.println("your amount after discount is : " + disamt3);
            }
            else{
                System.out.println("No discount");
            }
        }
        sc.close();
    }
}
