public class PowerOfOptimized {

    public static int pow(int n , int x){
         if(x==0 ){
            return 1 ; 
         }
        int ans = pow(n, x/2);
        ans= ans*ans ;
        if(x%2 !=0){
            ans*=n ;
        }
        return ans;
    }
    public static void main(String[] args) {
        int n = 3 ; 
        int x = 5 ; 
        
        System.out.println(pow(n , x));
        
        
    }
}
