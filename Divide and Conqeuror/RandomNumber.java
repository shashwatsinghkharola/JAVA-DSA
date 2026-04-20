import java.util.Random;

public class RandomNumber {

      static void randomNumber(int si , int ei){
          Random num = new Random() ; 
          int lo = si ; 
          int hi = ei ;
          for(int i = 0 ; i<10 ; i++){
              System.out.print(num.nextInt(hi-lo+1)+lo + " ") ;
          }
      }
    public static void main(String[] args) {
         randomNumber(10 , 90) ; 
    }
}
