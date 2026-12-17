public class methodoverloading {
    static int add(int a , int b){
        return a + b;
    } 
    static int add(int a , int b, int c){
        return a + b + c;
    } 
    static double add(double a , double b){
        return a + b;
    }  
    public static void main(String[] args) {
        System.out.println(add(1, 6));
        System.out.println(add(7,1,69));
        System.out.println(add(70.1,6.9));
    }
}
