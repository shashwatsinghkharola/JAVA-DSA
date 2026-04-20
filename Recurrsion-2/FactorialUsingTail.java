public class FactorialUsingTail {
    static int fact(int n , int ans){
        if (n==0) {
            return ans ;
        }

       return fact(n-1, ans*n );
      
    }
    public static void main(String[] args) {
        int n = 2 ; 
        System.out.println(fact(n , 1));
    }
}
