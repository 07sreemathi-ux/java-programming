class AnimalH {
    void food() {
        System.out.println("Animal is eating");
    }
}

class DogH extends AnimalH {
    void shout() {
        System.out.println("Dog is barking");
    }
}

class CatH extends AnimalH {
    void meow() {
        System.out.println("Cat is meowing");
    }
}

public class hierarchial {
    public static void main(String[] args) {
        DogH d = new DogH();
        CatH c = new CatH();
        d.food(); 
        d.shout();
        c.meow();
    }
}
