public class DiceRoll {

      static int count = 0 ;

     static void rollTheDice(int n , int target , int sum , String ans){
        if(sum == target){
          System.out.println(ans);
           count++ ;
           return ; 
        }
        if(sum>target){
            return ;
        }
        
         for(int i = 1 ; i<=n ; i++){
            rollTheDice(n, target, sum+i, ans+i);
         }


     }
    public static void main(String[] args) {
        int faces = 3; 
        int target = 3 ;
        rollTheDice(faces, target , 0 , "");
       

    }
}
