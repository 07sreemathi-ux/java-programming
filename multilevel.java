class milk{
    void displayProduct(){
        System.out.println("Milk = tea,cofee");
    }
}
class icecube extends milk{
    String products = "Sugar";
    void display(){
        System.out.println("Cold milk used for milkshakes in addition to " + products);
    }
}

class icecream extends icecube{
    String place = "Fridge";
    String tool = "Whisker";
    String flavor = "Chocolate";
    void displayFlavor(){
        System.out.println("by " + tool + " and adding " + flavor + " we get icecream and we have to place it in the " + place);
    }
}
public class multilevel {
    public static void main(String[] args) {
        icecream c = new icecream();
        c.displayProduct();
        c.display();
        c.displayFlavor();
    }
}
