public class TowerOfHanoi {
      static int count = 0 ;
    static void towerOfHanoi(int n , String src , String hlp , String des  ){
        if(n==0){
          return ;
        }
        count++ ;
        towerOfHanoi(n-1, src, des, hlp );
        System.out.println("Move "+n+"th disk from "+src+" to "+des);
         towerOfHanoi(n-1, hlp, src, des );

    

    }
    public static void main(String[] args) {
        int n = 3 ; 
       towerOfHanoi(n , "A" , "B" , "C" );
       System.out.println(count);

        
    }
}
