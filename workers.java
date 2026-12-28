abstract class working {
    String name;
    int em_id;
    String position;
    working(String name, int em_id, String position) {
        this.name = name;
        this.em_id = em_id;
        this.position = position;
    }
    void work() {
        System.out.println("Name : " + name + " | Employee ID : " + em_id + " | Position : " + position);
    }
    abstract void experience();
}
class manager extends working {
    manager(String name, int em_id, String position) {
        super(name, em_id, position);
    }
    @Override
    void experience() {
        System.out.println("Experience : 8+ years");
    }
}
class hr extends working {
    hr(String name, int em_id, String position) {
        super(name, em_id, position);
    }
    @Override
    void experience() {
        System.out.println("Experience : 10+ years");
    }
}
public class workers {
    public static void main(String[] args) {
        working m = new manager("ramu", 766346, "manager");
        working h = new hr("bala", 84576, "hr");
        m.work();
        m.experience();
        System.out.println();
        h.work();
        h.experience();
    }
}
