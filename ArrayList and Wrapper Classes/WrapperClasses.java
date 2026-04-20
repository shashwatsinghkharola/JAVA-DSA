public class WrapperClasses {
    public static void main(String[] args) {
        // int a = 10 ;
        // Integer a1 = 10 ;
        // a1 = a ; // autoboxing
        // a=a1 ;   // unboxing
        // Integer c1 = 15 ;
        // Integer c2 = 15 ;
        // Integer c3 = 157;   
        // Integer c4 = 157;
        // System.out.println(c1==c2); 
        // System.out.println(c3==c4);

        String s = "hello" ;
        String sq = new String("hello");

        System.out.println(s==sq);
        System.out.println(s.equals(sq));
    }
}
