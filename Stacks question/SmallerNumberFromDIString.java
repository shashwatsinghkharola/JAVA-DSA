import java.util.Stack;

public class SmallerNumberFromDIString {

    static String smallestLexoNumber(String s){
          int arr[] = new int[s.length()+1]; 
          Stack<Integer> st = new Stack<>() ; 
         int num = 1 ;   
          for(int i = 0 ; i<arr.length ; i++){
              if(i==s.length() || s.charAt(i) == 'I'){
                  arr[i] = num++ ; 
                  while (!st.isEmpty()) {
                       arr[st.pop()] = num++ ; 
                  }
              }
              else{
                  st.push(i);
              }
         }
        
        while (!st.isEmpty()) {
             arr[st.pop()] = num++ ; 
        } 
        
       StringBuilder str = new StringBuilder() ; 
       for(int i = 0 ; i<arr.length ; i++){
             str.append(arr[i]);
       }
       

       return str.toString();

    }
    public static void main(String[] args) {
          String s = "IIIDIDDD";
          System.out.println(smallestLexoNumber(s));
    }
}
