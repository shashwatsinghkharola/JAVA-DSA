public class Subarray_Sum_of_size_K {

    static int slidingWindow(int arr[] , int k){
        int sum = 0;
        int maxSum = 0 ;
       
          for(int i = 0 ; i<arr.length ; i++){
             
              if(i<k){
                  sum+= arr[i];
              }
              else{
                 sum-=arr[i-k];
                 sum+=arr[i];
              }
              maxSum = Math.max(maxSum, sum);
              
          }
          return maxSum ;
    }
    public static void main(String[] args) {
        int arr[] = {2,1,3,4,5,1,3,7,8,4,1};
        int k = 3  ;
        System.out.println(slidingWindow(arr , k));
    }
}
