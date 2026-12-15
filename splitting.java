public class splitting {
    public static void main(String[] args) {
        String str = " Python , Java , C++ ";
        String[] arr = str.split(",");
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
