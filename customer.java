import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> queue = new LinkedList<>();
        System.out.println("Enter 4 customer names:");
        for (int i = 0; i < 4; i++) {
            queue.add(sc.nextLine());
        }
        System.out.println("Queue: " + queue);
        System.out.print("Enter customer at beginning: ");
        queue.addFirst(sc.nextLine());
        System.out.println("Queue: " + queue);
        System.out.print("Enter customer at end: ");
        queue.addLast(sc.nextLine());
        System.out.println("Queue: " + queue);
        System.out.println("First customer: " + queue.peekFirst());
        System.out.println("Last customer: " + queue.peekLast());
        System.out.println("Served customer: " + queue.poll());
        System.out.println("Queue: " + queue);
        if (!queue.isEmpty()) {
            queue.removeLast();
        }
        System.out.println("After removing last: " + queue);
        System.out.print("Enter customer to search: ");
        String name = sc.nextLine();
        System.out.println("Present: " + queue.contains(name));
        System.out.println("Remaining customers: " + queue);
        System.out.println("Is queue empty? " + queue.isEmpty());
        sc.close();
    }
}
