import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {
       
    public static List<String> generate(int open , int close , List<String> l , int n , String ans){
        if( close == n){
            l.add(ans);
            return l ;
        }

        if(open>close){
        generate(open, close+1, l, n, ans+')');
        }
        if(open<n){
        generate(open+1, close, l, n, ans+ '(');
        }
   
        return l;
    }
    public static void main(String[] args) {
        int n = 3 ; 
        List<String> l = new ArrayList<>();
        System.out.println(generate(0,0,l , n , ""));
    }
}