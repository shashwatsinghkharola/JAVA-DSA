import java.util.Scanner;

public class BookAllocationProblem {


     public static boolean isPossible(int arr[] , int n , int m , int mid){
           int cs = 1 ;
           int sum = 0 ; 
           for(int i = 0 ; i <n ; i++){

             if (arr[i]>mid) return false ;
               if(arr[i]+sum <=mid){
                  sum+=arr[i];
               }
               else{
                   cs++ ;
                   sum = arr[i];
               }
               if(cs>m)return false ;
           }
        return true ;
     }
    public static int allocation(int arr[] , int n , int m , int maxRead){
         int lo = 0 ;
         int hi = maxRead ;
         int ans = 0 ; 
         while (lo<=hi) {
              int mid = lo+(hi-lo)/2 ;
              if(isPossible(arr , n , m  , mid)){
                  ans = mid ;
                  hi = mid-1 ;
              }
              else{
                 lo = mid+1 ;
              }
         }
         return ans ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int t = sc.nextInt();
        while (t-->0) {
             int n = sc.nextInt();
             int m = sc.nextInt();
             int arr[] = new int[n];
             int sum = 0 ;
             for(int i = 0 ; i<n ; i++){
                 arr[i] = sc.nextInt() ;
                 sum += arr[i];
             }
             System.out.println(allocation(arr , n , m , sum));
        }
    }
}
