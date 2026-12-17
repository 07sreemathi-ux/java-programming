class passobject {
    String name;
}
public class passbyobject{
    static void changeName(passobject s){
        s.name = "Bolu";
    }
    public static void main(String[] args) {
        passobject s1 = new passobject();
        s1.name = "Dolu";
        System.out.println("Before : " + s1.name);
        changeName(s1);
        System.out.println("After : " + s1.name);
    }
}

