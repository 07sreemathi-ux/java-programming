import java.util.Scanner;
class Calculate {
    void bonus(double salary) {
        double bonus = salary * 0.10;
        double total = salary + bonus;
        System.out.println("Employee salary with bonus: " + total);
    }
}
class BonusManager extends Calculate {
    @Override
    void bonus(double salary) {
        double bonus = salary * 0.15;
        double total = salary + bonus;
        System.out.println("Manager salary with bonus: " + total);
    }
}
public class employeedetails {
    public static void main(String[] args) {
        Calculate e = new BonusManager();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        e.bonus(salary);
        sc.close();
    }
}

