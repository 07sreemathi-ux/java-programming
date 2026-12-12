public class accessarray {
    public static void main(String[] args) {
        int[] a = {56,87,90};
        System.out.println("Method : 1");
        for (int i = 0; i < a.length; i++){
            System.out.println(a[i]);
        }

        int[] b = new int[3];

        b[0] = 56;
        b[1] = 87;
        b[2] = 90;

        System.out.println("Method : 2");
        for (int i = 0; i < b.length; i++){
            System.out.println(b[i]);
        }
    }
}
