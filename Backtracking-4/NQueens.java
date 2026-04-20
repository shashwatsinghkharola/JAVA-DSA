import java.util.Arrays;

class NQueens{

    static boolean isSafe(char board[][] , int row , int col){
        int n = board.length ;
        for(int i =0 ; i<n ; i++){
            if(board[row][i]=='Q')return false ;
        }
        for(int i = 0 ; i<n ; i++){
            if(board[i][col]=='Q')return false ;
        }
        int i  = row ; 
        int j = col  ; 
        while (i>=0 && j>=0) {
            if(board[i][j]=='Q')return false ;
            i--;
            j--;
        }
        i =row ;
        j = col ;
        while(i<n && j<n){
            if(board[i][j]=='Q')return false ;
            i++ ;
            j++ ;
        }
        i =row ;
        j = col ;
        while(i<n && j>=0){
            if(board[i][j]=='Q')return false ;
            i++ ;
            j-- ;
        }
        i =row ;
        j = col ;
        while(i>=0 && j<n){
            if(board[i][j]=='Q')return false ;
            i-- ;
            j++ ;
        }
   
       return true ;
    }

    static void solution(char board[][] ,   int row , int q){

        if(q == board.length){
            for(int i = 0 ; i<board.length ; i++){
                for(int j = 0 ; j<board.length ; j++){
                    System.out.print(board[i][j]);
                }
                System.out.println();
            }
            System.out.println();
            return ;
        }
        // if(row == board.length)return ;

        for(int i = 0 ; i<board.length ; i++){
             if(isSafe(board , row , i   )){
                  board[row][i] = 'Q' ;
                  solution(board, row+1 , q+1);
                  board[row][i] = 'X';
             }
        }
    }
    public static void main(String[] args) {
        int n = 4 ;
        char board[][] = new char[n][n];
        for(int i = 0 ; i<n ; i++){
            Arrays.fill(board[i], 'X');
        }
       

        solution(board , 0 ,0);
    }
}