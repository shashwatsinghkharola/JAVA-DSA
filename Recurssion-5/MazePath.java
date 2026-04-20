public class MazePath {
       static int count = 0 ;
     static int path(int sr , int sc , int er , int ec ,  String ans){
        if(sr==er && sc==ec){
           System.out.println(ans);
           return 1 ;
        }
        if(sr>er || sc>ec)return 0;
    
        
         return path(sr+1, sc, er, ec, ans+'V')+path(sr, sc+1, er, ec, ans+'H');
                                          
     }
    public static void main(String[] args) { 
        int row = 4; 
        int col = 5; 
        System.out.println("\n"+path(0 , 0 , row-1 , col-1 , ""));
        
    }
}
