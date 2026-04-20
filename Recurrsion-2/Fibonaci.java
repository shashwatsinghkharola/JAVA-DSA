public class Fibonaci {

    static int fibo(int n){
        if(n==1 || n==0)return n ;
        return fibo(n-1)+fibo(n-2);
    }
    static int fibo_2(int n , int a , int b ){
        if(n==0){
            
            return a ;
        }
     
        return fibo_2(n-1, b , a+b);

      
    }
    static int WithLoop(int n){
        int a = 0 ; 
        int b = 1 ;
        int ans = 0 ;
        for(int i = 2  ; i<=n ; i++){
             ans = a+b ;
             a = b ;
             b = ans ;
        }
        return ans ;
    }
    public static void main(String[] args) {
        int n = 7; 
        // System.out.println(fibo(n));
    //    System.out.println(fibo_2(n , 0 , 1 )); 
       System.out.println(WithLoop(n));
    }
}
