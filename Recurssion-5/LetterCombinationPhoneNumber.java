import java.util.ArrayList;
import java.util.List;

public class LetterCombinationPhoneNumber {
    static String keys[] = {"" , "" , "abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tuv" , "wxyz"};

    static List<String> keypad(String s , String ans , List<String> l){
        if(s.length()==0){
            l.add(ans);
            return l ;
        }
       char ch = s.charAt(0);
       String  press = keys[ch-48];
       for(int i = 0 ; i<press.length() ; i++){
           keypad(s.substring(1), ans+press.charAt(i) , l);
       } 
       return l ; 
    }
    public static void main(String[] args) {
        String s = "23";
        List<String> l = new ArrayList<>() ;
         System.out.println(keypad(s , "" , l));
    }
}
