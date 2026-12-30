import java.util.*;
public class sorting {
    public static void main(String[] args) {
        ArrayList<Integer> mark = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("total number of marks : ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            int marks = sc.nextInt();
            mark.add(marks);
        }
        Collections.sort(mark);
        System.out.println("Asscendin order");
        System.out.println(mark);
        System.out.println("------------------------------");
        Collections.sort(mark, Collections.reverseOrder());
        System.out.println("Descending order");
        System.out.println(mark);
        sc.close();
    }
}
