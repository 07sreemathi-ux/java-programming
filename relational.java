public class relational {
    public static void main( String[] args){
        int a = 7;
        int b = 77;
        int c = 8;
        int d = 7;
        System.out.println(a==b);
        System.out.println(a!=b);
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(c>=a);
        System.out.println(c<=b);
        System.out.println(a==d);
        System.out.println(a<=d);
        System.out.println(a!=d);
        System.out.println( "AND : " + ((a<b) && (c>d)));
        System.out.println( "OR  : " + ((a>b) || (c>b)));
        System.out.println( "NOT : " + !(a==c));
        boolean feepaid = true;
        boolean haspaid = false;
        System.out.println(feepaid && !haspaid);
        System.out.println(feepaid || haspaid);
        System.out.println(!haspaid);
    }
}
