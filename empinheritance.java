class emp {
    String emp_id = "1234";
    String name = "Ram";
    double salary = 15000;
    void displayDetails(){
        System.out.println(emp_id);
        System.out.println(name);
        System.out.println(salary);
        System.out.println("-------------------");
    }
}
class developer extends emp{

}
class manager extends emp{

}
public class empinheritance{
    public static void main(String[] args) {
        developer d = new developer();
        manager m = new manager();
        d.displayDetails();
        m.displayDetails();
    }
}