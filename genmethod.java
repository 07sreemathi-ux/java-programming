public class genmethod {
    public static <T,u> void display(T name , u mark){
        System.out.println("Student name : " + name + " | mark :  " + mark );
    }
    public static void main(String[] args) {
        display("namu",90);
        display("Java", 87);
        display("anu", 77.77);
        display("asha" ,87);
    }
}
