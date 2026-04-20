import java.util.Stack;

public class LargestAreaHistogram {

    static int maximumArea(int arr[]) {
        Stack<Integer> st = new Stack<>();
        int maxArea = -1;
        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                int h = arr[st.pop()];
                int r = i;
                if (st.isEmpty()) {
                    maxArea = Math.max(maxArea, h * r);
                } else {
                    int l = st.peek();
                    maxArea = Math.max(maxArea, h * (r - l - 1));
                }
            }
            st.push(i);
        }
        int r = arr.length;
        while (!st.isEmpty()) {
            int h = arr[st.pop()];
            if (st.isEmpty()) {
                maxArea = Math.max(maxArea, h * r);
            } else {
                int l = st.peek();
                maxArea = Math.max(maxArea, h * (r - l - 1));
            }
        }
        
        return maxArea;
    }

    public static void main(String[] args) {
        int arr[] = { 2, 1, 5, 6, 2, 3 };
        System.out.println(maximumArea(arr));
    }
}
