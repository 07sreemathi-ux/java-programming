abstract class domasticanimal{
    abstract void sound();
}
class Dog extends domasticanimal{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends domasticanimal{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
public class abs {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        c.sound();
    }
}
