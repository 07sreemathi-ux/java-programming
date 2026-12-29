import java.util.*;
public class movies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        LinkedList<String> movies = new LinkedList<>();
        System.out.println("Enter movies : ");
        sc.nextLine();
        for(int i = 0; i < n; i++){
            String mname = sc.nextLine();
            movies.add(mname);
        }
        System.out.println(movies);
        movies.addFirst("Interstellar");
        System.out.println(movies);
        movies.addLast("NUN");
        System.out.println(movies.peek());
        System.out.println(movies.poll());
        System.out.println(movies.remove("RRR"));
        System.out.println(movies.contains("GOAT"));
        System.out.println(movies.size());
        System.out.println(movies);
        sc.close();
    }
}
