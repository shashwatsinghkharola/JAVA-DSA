public class MinCostClimStair {

    static int minCost(int arr[], int idx) {
        if (idx >= arr.length)
            return 0;
        int oneStep = arr[idx] + minCost(arr, idx + 1);
        int twoStep = arr[idx] + minCost(arr, idx + 2);

        return Math.min(oneStep, twoStep);
    }

    static int tabulate(int arr[]) {
        int dp[] = new int[arr.length];
        dp[0] = arr[0];
        dp[1] = arr[1];

        for (int i = 2; i < dp.length; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]) + arr[i];
        }

        return Math.min(dp[dp.length - 1], dp[dp.length - 2]);
    }

    static int spaceOptimize(int arr[]) {
        int a = arr[0];
        int b = arr[1];
        for (int i = 2; i < arr.length; i++) {
            a = b;
            b = Math.min(a, b) + arr[i];
        }

        return Math.min(a, b);
    }

    public static void main(String[] args) {
        int[] arr = { 10, 15, 20 };
        // int a = minCost(arr, 0);
        // int b = minCost(arr, 1);
        // System.out.println(Math.min(a, b));
        // System.out.println(tabulate(arr));
        System.out.println(spaceOptimize(arr));
    }
}
