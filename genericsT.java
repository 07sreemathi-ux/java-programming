class box<T>{
    T val;
    box(T val){
        this.val = val;
    }
    void display(){
        System.out.println("VALUE : " + val );
    }
}
public class genericsT{
    public static void main(String[] args) {
        box<Integer> o1 = new box<>(7);
        box<String> o2 = new box<>("Seven");
        box<Double> o3 = new box<>(7.77);
        o1.display();
        o2.display();
        o3.display();
    }
}