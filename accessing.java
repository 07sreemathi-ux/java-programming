import java.util.*;
public class accessing {
    public static void main(String[] args) {
        List<String> things = new ArrayList<>();
        things.add("milk");
        things.add("cabbage");
        things.add("chocolate");
        things.add("sprite");
        things.add("eggs");
        things.add("soap");
        System.out.println("Initial list : " + things);
        things.set(1,"noodles");
        System.out.println(things.contains("eggs"));
        things.remove(3);
        System.out.println("Final list : " + things);
    }
}
