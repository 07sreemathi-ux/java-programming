public class egpassbyvalue {
    static void change(String x){
        x = "Anu";
        System.out.println("Inside Method : " + x);
    }
    public static void main(String[] args){
        String a = "Anu S";
        System.out.println("Before changing : " + a);
        change(a);
        System.out.println("After changing : " + a);
    }
    
}
