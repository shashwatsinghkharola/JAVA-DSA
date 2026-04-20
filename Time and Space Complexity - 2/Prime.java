public class Prime {

    public static void print(int n ){
        boolean flag = false ;
        for(int i = 1; i<=n ; i+=2 ){
            for(int j = 2 ; j<=n ; j++ ){
                if(i==j )continue ;
                if(i%j==0){
                    flag = true ;
                    break ; 
                }
            }
            if(!flag)System.out.println(i);
            flag = false ;
            
        }
    }

    public static void display(int n){
        boolean flag = false ;
        for(int i = 1; i<=n ; i++ ){
            for(int j = 2 ; j*j<=n ; j++ ){
                if(i==j )continue ;
                if(i%j==0){
                    flag = true ;
                    break ; 
                }
            }
            if(!flag)System.out.println(i);
            flag = false ;
            
        }
    }

    public static boolean monuBhaiya(int n){
          int div =2 ; 
          while(div*div<=n){
              if(n%div == 0)return false ;
              div++ ;
          }
          return true ;
    }

    public static void main(String[] args) {
        
        // print(n);
        // display(n);
        System.out.println(monuBhaiya(9));
    }
}
