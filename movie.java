
import java.util.*;


public class movie {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> movies = new ArrayList<>();

        System.out.println("Enter 4 movies:");

        for (int i = 0; i < 4; i++) {
            movies.add(sc.nextLine());
        }

        System.out.println("Movies: " + movies);

        System.out.print("Enter position to add: ");
        int pos = sc.nextInt();
        sc.nextLine();

        if (pos >= 0 && pos <= movies.size()) {
            System.out.print("Enter new movie: ");
            String name = sc.nextLine();
            movies.add(pos, name);
        } else {
            System.out.println("Invalid position");
        }

        System.out.print("Enter movie to remove: ");
        String remove = sc.nextLine();
        movies.remove(remove);

        System.out.print("Enter movie to search: ");
        String search = sc.nextLine();
        System.out.println("Present: " + movies.contains(search));

        System.out.print("Enter index to display: ");
        int index = sc.nextInt();

        if (index >= 0 && index < movies.size()) {
            System.out.println("Movie: " + movies.get(index));
        } else {
            System.out.println("Invalid index");
        }

        Collections.sort(movies);

        System.out.println("Final Watchlist: " + movies);
        System.out.println("Total Movies: " + movies.size());
        sc.close();
    }
}
