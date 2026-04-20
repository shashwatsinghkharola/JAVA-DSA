
/**
 * Imagine you have a collection of N wines placed next to each other on the
 * shelf. The price of ith wine is pi(Prices of different wines are different).
 * Because wine gets better every year supposing today is year 1, on year y the
 * price would be y*pi i.e y times the value of the initial year. You want to
 * sell all wines but you have to sell one wine per year. One more constraint on
 * each year you are allowed to sell either leftmost or rightmost wine on the
 * shelf. You are not allowed to reorder. You have to find the maximum profit
 **/

public class Wine_Problem {
    static int solve(int arr[], int st, int ei) {
        if (st > ei) {
            return 0;
        }

        int first = solve(arr, st + 1, ei) + arr[st] * (arr.length - (ei - st));
        int second = solve(arr, st, ei - 1) + arr[ei] * (arr.length - (ei - st));

        return Math.max(first, second);
    }

    static int BottomUp(int arr[]) {
        int dp[][] = new int[arr.length][arr.length];

        int year = arr.length;
        for (int i = 0; i < arr.length; i++) {
            dp[i][i] = year * arr[i];
        }
        year--;

        for (int slide = 1; slide < arr.length; slide++) {
            for (int j = slide; j < arr.length; j++) {
                int i = j - slide;
                dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]) + arr[j] * year;
            }
            year--;
        }

        return dp[0][dp.length - 1];
    }

    public static void main(String[] args) {
        int arr[] = { 2, 3, 5, 1, 4 };
        System.out.println(solve(arr, 0, arr.length - 1));
    }
}
