public class PaintersPartionProblem {

      static boolean isPossible(int arr[] , int k , int mid){
            int now = 1 ;
            int time = 0 ;
        
            for(int i = 0 ; i<arr.length ; i++){
                if(arr[i]>mid)return false ;
                 if(arr[i]+time<=mid){
                    time +=arr[i];
                 }
                 else{
                     now++ ;
                     time = arr[i] ;
                 }
                 if(now>k){
                    return false ;
                 }
            }
            return true ;
      }
     static int minTime(int arr[] , int k){
        int lo = 0 ;
        int hi = 0 ;
        int ans = 0 ;
        
        for(int i = 0 ; i<arr.length ; i++ ){
            hi +=arr[i] ;
        }
        while(lo<=hi){
             int mid = lo + (hi-lo)/2 ;
             if(isPossible(arr , k , mid)){
                ans = mid ;
                hi = mid -1 ;
             }
             else{
                lo = mid+1 ;
             }
        }
        return ans ;
     } 
 
    public static void main(String[] args) {
        int arr[] = {100, 200, 300, 400};
        int k = 1 ;
        System.out.println(minTime(arr , k));
    }
}
