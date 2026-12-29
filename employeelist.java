import java.util.*;
public class employeelist {
    public static void main(String[] args) {
        ArrayList<Integer> salarylist = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter total employees : ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            System.out.println("Enter salary : ");
            int salary = sc.nextInt();
            salarylist.add(salary);
        }
        System.out.println(salarylist.size());
        System.out.println(salarylist.contains(25000));
        salarylist.set(2,300000);
        System.out.println(salarylist);
        sc.close();
    }
}
