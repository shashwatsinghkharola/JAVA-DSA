public class TrappingRainWater {

    static int totalWater(int arr[]){
        int n = arr.length;
        int right[] = new int[n];

        right[n-1] = arr[n-1];
        for(int i = n-2 ; i>=0 ; i--){
            right[i] = Math.max(arr[i] , right[i+1]);
        }
        int left = Integer.MIN_VALUE ;
        int totalWater = 0 ;
        for(int i = 0 ; i<n ; i++){
            left = Math.max(arr[i] , left);
            totalWater += Math.min(left , right[i]) - arr[i] ;
        }
     return totalWater ;
        
    }
    public static void main(String[] args) {
        int arr[] = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(totalWater(arr));
    }
}
