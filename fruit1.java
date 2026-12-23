abstract class fruit{
    String fruit;
    fruit(String fruit){
        this.fruit = fruit;
    }
    abstract void tastyfruit();
}
class mango extends fruit{
    mango(){
        super("mango");
    }
    void tastyfruit(){
        System.out.println("Buying : " + fruit);
        System.out.println("Cutting : " + fruit);
        System.out.println(fruit + " Ready");
    }
}
class orange extends fruit{
    orange(){
        super("orange");
    }
    void tastyfruit(){
        System.out.println("Buying : " + fruit);
        System.out.println("Cutting : " + fruit);
        System.out.println(fruit + " Ready");
    }
}
public class fruit1 {
    public static void main(String[] args) {
        fruit f1 = new mango();
        fruit f2 = new orange();

        f1.tastyfruit();
        System.out.println();
        f2.tastyfruit();
    }
}
