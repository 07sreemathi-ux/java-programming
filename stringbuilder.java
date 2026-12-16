public class stringbuilder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("Enter any word : " + sb);
        sb.insert(2, "XXX");
        System.out.println("Insert letters : " + sb);
        sb.append("World");
        System.out.println("Appending : " + sb);
        sb.delete(2,4);
        System.out.println("deleting : " + sb);
        sb.deleteCharAt(2);
        System.out.println("Delete at particular index : " + sb);
        sb.replace(0,5, "World ");
        System.out.println("Replacing word : " + sb);
        sb.setCharAt(6 , 'w');
        System.out.println("Change char : " + sb);
        System.out.print("Reversing : ");
        sb.reverse();
        System.out.println(sb);
        System.out.println("Length : " + sb.length());
        System.out.println("Accessing specific characters : " + sb.charAt(0));
        System.out.println("To find the capacity : " + sb.capacity());
    }
}
