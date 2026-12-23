class vehical {
    void sound(){
        System.out.println("vehical sound");
    }
}
class car extends vehical{
    @Override
    void sound(){
        System.out.println("car sound");
    }
}
class bike extends vehical{
    @Override
    void sound(){
        System.out.println("bike sound");
    }
}
class bus extends vehical{
    @Override
    void sound(){
        System.out.println("Bus sound");
    }
}
public class vehicalsound {
    public static void main(String[] args) {
        vehical c = new car();
        vehical bi = new bike();
        vehical bu = new  bus();
        c.sound();
        bi.sound();
        bu.sound();
    }
}
