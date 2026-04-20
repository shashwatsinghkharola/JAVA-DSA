public class LexographicalCounting {

     static void count(int n , int ans){
        if(ans>n){
            return ;
        }
        if(ans!=0){
        System.out.println(ans);
        }
        if(ans==0){
            for(int i = 1 ; i<=9 ; i++ ){
                
                count(n, (ans*10)+i);
            }
        }
        else{
            for(int i = 0 ; i<=9 ; i++){
                
                count(n, (ans*10)+i);
            }
        }
        
     }
    public static void main(String[] args) {
        int n = 2 ; 
        count(n , 0);
    }
}