public class StringPartitioning {

    static boolean isPalindrome(String ans){
        int i = 0 ; 
        int j = ans.length() - 1 ;
      
        while(i<j){
            while(!Character.isLetter(ans.charAt(i))){
                 i++ ;
            }
            while (!Character.isLetter(ans.charAt(j))) {
                j--;
            }
            if(ans.charAt(i)!=ans.charAt(j)) return false ;
            i++;
            j--;
        }
        return true ;
    }

    static void partitioning(String ques , String ans){
       if(ques.length()==0 ){

        System.out.println(ans);
        
        return ;
       }
    
        for(int i = 1 ; i<=ques.length() ; i++){
            String s = ques.substring(0, i);
            if(isPalindrome(s)){
            partitioning(ques.substring(i), ans+s+"|");
            }
        }
    }
    public static void main(String[] args) {
        String ques = "aab";
      
        partitioning(ques , "");
    }
}