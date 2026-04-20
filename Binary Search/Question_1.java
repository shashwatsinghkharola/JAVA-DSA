public class Question_1 {

    static int solve(int x , int n){
         int lo = 1 ; 
         int hi = n ;
         int ans = 0 ;
         while(lo<=hi){
             int mid = (lo+hi)/2 ;
             if(Math.pow(mid , x) <= n){
                ans = mid ;
                lo = mid+1 ;
             }
             else{
                hi = mid-1 ;
             }
         }

         return ans ;
    }
    public static void main(String[] args) {
        int x = 3 ;
        int n = 87 ;
        System.out.println(solve(x , n)); 
    }
}
