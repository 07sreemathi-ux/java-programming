abstract class travel{
    String brand;
    travel(String brand){
        this.brand = brand;
    }
    void start(){
        System.out.println(brand + "started");
    }
    abstract void fueltype();
}

class car extends travel{

    car(String brand){
        super(brand);
    }
    void fueltype(){
        System.out.println("Petrol");
    }
}
class bike extends travel{
    bike(String brand){
        super(brand);
    }
    void fueltype(){
        System.out.println("Diesel");
    }
}
public class vehical {
    public static void main(String[] args) {
        travel c = new car("BMW ");
        travel b = new bike("duke ");
        c.start();
        c.fueltype();
        b.start();
        b.fueltype();
    }
}
