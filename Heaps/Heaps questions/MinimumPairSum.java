import java.util.PriorityQueue;

public class MinimumPairSum {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4 };
        System.out.println(minSum(arr));
    }

    public static int minSum(int arr[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int e : arr) {
            pq.add(e);
        }

        int ans = 0;
        while (pq.size()>1) {
            int x = pq.poll() ; 
            int y = pq.poll() ; 
            ans += x + y;
            pq.add(x+y);

        }
        return ans;
    }
}
