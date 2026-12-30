import java.util.*;
public class hashset {
    public static void main(String[] args) {
        HashSet<String> course = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of course");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter courses");
        for(int i =0; i < n; i++){
            String cname = sc.nextLine();
            course.add(cname);
        }
        System.out.println(course.contains("c++"));
        System.out.println(course.remove("c++"));
        System.out.println(course);
        System.out.println(course.size());
        sc.close();
    }
}
