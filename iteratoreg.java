import java.util.*;
public class iteratoreg {
    public static void main(String[] args){
        ArrayList<String> student = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students :");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++){
            String name = sc.nextLine();
            student.add(name);
        }
        Iterator<String> ite = student.iterator();
        while ((ite.hasNext())) {
            String data = ite.next();
            if(data.equals("bob")){
                ite.remove();
            }
        }
        System.out.println("updated student list : ");
        System.out.println(student);
        sc.close();
    }
}
