import java.util.*;
public class linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<String> movie = new LinkedHashSet<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of movies :");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter movies : ");
        for(int i = 0; i < n; i++){
            String mname = sc.nextLine();
            movie.add(mname);
        }
        System.out.println(movie);
        movie.remove("RRR");
        System.out.println(movie);
        sc.close();
    }
}
