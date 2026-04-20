public class PowerOfUsingTail {
    static int powerOf(int x , int n , int ans){
         if(n==0){
            return ans ;
         }
         return powerOf(x, n-1, ans*x);
    }
    public static void main(String[] args) {
        int x = 2 ;
        int n = 3 ;
        System.out.println(powerOf(x , n , 1));
    }
}
