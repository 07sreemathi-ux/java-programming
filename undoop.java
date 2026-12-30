
import java.util.*;

class undoop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> actions = new Vector<>();
        Stack<String> stack = new Stack<>();

        System.out.print("Enter number of actions: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter actions:");

        for (int i = 0; i < n; i++) {
            String action = sc.nextLine();
            actions.add(action);
            stack.push(action);
        }

        System.out.println("Original Actions: " + actions);

        if (!stack.empty()) {
            System.out.println("Recent Action: " + stack.peek());
            System.out.println("Undo Action: " + stack.pop());
        } else {
            System.out.println("Nothing to undo");
        }

        System.out.print("Enter new action: ");
        String newAction = sc.nextLine();
        stack.push(newAction);

        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        System.out.println("Search Position: " + stack.search(search));

        System.out.println("Is Stack Empty? " + stack.empty());

        System.out.println("Final Stack: " + stack);
        System.out.println("Original Vector: " + actions);
        sc.close();
    }
}
