public class QueenPermutations {
       static int count = 0 ;
    static void permutation(int board ,  String ans , int q  , int placed ,     boolean isVisited[] ){
       if(placed==q){
           System.out.println(ans);
           count++ ;
           return ;
       }

        for(int i = 0 ; i<board ; i++){
             if(isVisited[i]==false){
                isVisited[i]=true ;
             permutation(board, ans+'b'+i+'q'+placed , q, placed+1, isVisited );
               isVisited[i]=false ;
             }
        }
    }
    public static void main(String[] args) {
        int n = 4 ;
        int q = 2 ; 
        boolean isVisited[] = new boolean[n];
        permutation(4 , "" , q , 0 , isVisited );
        System.out.println(count);
    }
}
