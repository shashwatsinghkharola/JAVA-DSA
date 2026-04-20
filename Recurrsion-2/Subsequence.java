public class Subsequence {

    static void solve(String s , String ans ){
        if(s.length()==0){
            System.out.print(ans + " ");
            return;
        }
        
        char ch = s.charAt(0);
        solve(s.substring(1 , s.length()), ans+ch);
        solve(s.substring(1 , s.length()), ans);

      
    }
    public static void main(String[] args) {
        String s = "abc";
        solve(s , "");
    }
}
