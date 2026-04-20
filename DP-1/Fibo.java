import java.lang.reflect.Array;
import java.util.Arrays;

public class Fibo {
    static int arr[];

    static int fibo(int n) {
        if (n == 1 || n == 0) {
            return n;
        }

        if (arr[n] != -1)
            return arr[n];

        return arr[n] = fibo(n - 1) + fibo(n - 2);
    }

    public static void main(String[] args) {
        int n = 8;
        arr = new int[n + 1];
        Arrays.fill(arr, -1);
        System.out.println(fibo(n));
    }
}
