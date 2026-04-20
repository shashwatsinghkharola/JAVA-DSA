import java.util.Arrays;
import java.util.Stack;

public class StocksSpan {
    
     static int[] solution(int arr[]){
         int ans[] = new int[arr.length];
         Stack<Integer> st = new Stack<>();
         for(int i = 0 ; i<arr.length ; i++){
            while(!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop() ; 
            }
            if(st.isEmpty()){
                ans[i] = i+1 ;
            }
            else{
                ans[i] = i - st.peek();
            }
            st.push(i);
         }
         return ans ; 
     } 
    public static void main(String[] args) {
        int arr[] = {30 , 35 , 40 , 38 , 35};
        System.out.println(Arrays.toString(solution(arr)));
    }
}