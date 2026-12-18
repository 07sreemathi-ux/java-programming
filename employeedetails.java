import java.util.Scanner;
public class employeedetails {
    String name;
    int age;
    int salary;

    employeedetails(String n, int a , int s){
        name = n;
        age = a;
        salary = s;
    }
    void display(){
        System.out.println("Employee name : " + name);
        System.out.println("Employee age : " + age);
        System.out.println("Employee salary : " + salary);
    }
    public static void main(String[] args) {
        employeedetails e1 = new employeedetails("Anu",20,456867);
        employeedetails e2 = new employeedetails("Bala",20,748547);

        e1.display();
        e2.display();
    }
    
}
