public class CoinToss {

    static int toss(int n , String ans){
        if(ans.length()==n){
            System.out.println(ans);
            return 1 ;
        }
         return toss(n, ans+'H')+ toss(n, ans+'T');
                             
    }
    static void coinToss(int n , String ans){
         if(n == 0 ){
            System.out.println(ans);
            return ;
         }
         if(   ans == ""  || ans.charAt(ans.length()-1)!='H' ){
             coinToss(n-1, ans+'H');
         }
         coinToss(n-1, ans+'T');

         
    }

    public static void main(String[] args) {
        int n = 2 ; 
        // System.out.println("\n" + toss(n , ""));
        coinToss(n , "");
    }
}
