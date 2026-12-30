import java.util.*;
public class previouseg {
    public static void main(String[] args){
        ArrayList<String> subject = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total subject :");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++){
            String name = sc.nextLine();
            subject.add(name);
        }
        ListIterator<String> ite = subject.listIterator();
        System.out.println("-----------------------------");
        System.out.println("from forward");
        while ((ite.hasNext())) {
            String data = ite.next();
            System.out.println(data);
        }
        System.out.println("-----------------------------");
        System.out.println("from backward");
        while (ite.hasPrevious()) {
            String data = ite.previous();
            System.out.println(data);
        }
        sc.close();
    }
}
