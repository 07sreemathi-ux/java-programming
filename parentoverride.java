class animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class dog extends animal{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class cat extends animal{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
public class parentoverride {
    public static void main(String[] args) {
        dog d = new dog();
        cat c = new cat();
        d.sound();
        c.sound();
    }
}