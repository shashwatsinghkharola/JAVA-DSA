import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement {

    static int[] nextGreater(int arr[]) {
        Stack<Integer> st = new Stack<>();
        int ans[] = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
                ans[st.pop()] = arr[i];
            }
            st.push(i);
        }
        while (!st.isEmpty()) {
            ans[st.pop()] = -1;
        }
        return ans;

    }
    static int[] prevGreaterElement(int arr[]){
        Stack<Integer> st = new Stack<>() ; 
        int ans[] = new int[arr.length] ; 
        for(int i = 0 ; i<arr.length ; i++){
            while(!st.isEmpty() && arr[i]>=arr[st.peek()]){
                st.pop() ; 
            }
            if(st.isEmpty()){
                ans[i] = -1 ; 
            }else{
                ans[i] = arr[st.peek()];
            }
            st.push(i) ; 
             
        }

      
        return ans;

    }

    public static void main(String[] args) {
        int arr[] = { 1, 3, 2, 4 };
        System.out.println(Arrays.toString(nextGreater(arr)));
        System.out.println(Arrays.toString(prevGreaterElement(arr)));
    }
}
