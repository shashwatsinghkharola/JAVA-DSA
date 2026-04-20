import java.util.Arrays;

public class HouseRobber {

    static int memo(int nums[], int idx, int dp[]) {
        if (idx >= nums.length) {
            return 0;
        }
        if (dp[idx] != -1)
            return dp[idx];
        int pick = nums[idx] + memo(nums, idx + 2, dp);
        int skip = memo(nums, idx + 1, dp);

        return dp[idx] = Math.max(pick, skip);
    }

    static int tabulation(int nums[]){
       int n = nums.length ; 
       int dp[] = new int[nums.length] ;
       dp[0] = nums[0] ; 
       dp[1] = Math.min(dp[0], nums[1]) ;
       for(int i = 2 ; i<n ; i++){
           dp[i] = Math.max(dp[i-2]+nums[i], dp[i-1]) ; 
       }

       return dp[nums.length -1 ];
    }

    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 1 };
        int dp[] = new int[nums.length];
        Arrays.fill(dp, -1);
        System.out.println(memo(nums, 0, dp));
        System.out.println(tabulation(nums));
    }
}
