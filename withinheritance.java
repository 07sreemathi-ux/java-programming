class college1 {
    String college ="NGP-college";
    void display(){
        System.out.println(college);
    }
}
class student extends college1{

}

class teacher extends college1{

}
public class withinheritance{
    public static void main(String[] args) {
        student s = new student();
        teacher t = new teacher();
        s.display();
        t.display();
    }
}
