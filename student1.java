public class student1 {
    String name;
    int age;
    student1 (String n, int a){
        name = n;
        age = a;
    }
    void  display(){
        System.out.println("Student name : " + name);
        System.out.println("Student age : " + age);
    }
    public static void main(String[] args){
        student1 s1 = new student1("Anu" , 21);
        student1 s2 = new student1("bala" , 20);

        s1.display();
        s2.display();
    }
}
