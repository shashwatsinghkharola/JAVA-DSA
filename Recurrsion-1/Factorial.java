import java.math.BigInteger;

public class Factorial {
    public static BigInteger fact(BigInteger n){
        if(n==BigInteger.ZERO){
            return BigInteger.ONE ;
        }
        
        return n.multiply(fact(n.subtract(BigInteger.ONE)));
    }
    public static void main(String[] args) {
        BigInteger n = BigInteger.valueOf(50);
        System.out.println(fact(n));
    }
}
