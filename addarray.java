import java.util.*;
public class addarray {
    public static void main(String[] args) {
        ArrayList<Integer> values = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter input : ");
        String n = sc.nextLine();
        String[] num = n.split(" ");
        @SuppressWarnings("unused")
        boolean invalid = false;
        for (String x : num){
            try{
                values.add(Integer.parseInt(x));
            }catch(NumberFormatException e){
                invalid = true;
            }
        }
        if(values.isEmpty()){
            System.out.println("No valid integer to calculate averagae.");
        }else{
            double sum = 0;
            for(int y : values){
                sum += y;
            }
            double avg = sum/values.size();
            System.out.println("The average is: " + avg);
        }
        sc.close();
    }
}
