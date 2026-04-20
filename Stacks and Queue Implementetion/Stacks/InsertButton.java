import java.util.Stack;
public class InsertButton {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(50);
        st.push(40);
        st.push(30);
        System.out.println(st);
        insertAtBottom(st, -9);
        System.out.println(st);
    }

    static void insertAtBottom(Stack<Integer>st , int x){
        if(st.size()==0){
            st.push(x);
            return;
        }
        int val = st.pop() ; 
        insertAtBottom(st , x);
        st.push(val);
    }
}
