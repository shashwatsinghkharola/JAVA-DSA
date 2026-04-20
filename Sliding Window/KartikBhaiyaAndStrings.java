import java.util.*;

public class KartikBhaiyaAndStrings {

     public static int maxString(int k , String s , char ch){
           int start = 0 ;
           int end = 0 ; 
            int ans  = 0 ; 
            int flips = 0 ;
           while(end<s.length()){
               if(s.charAt(end)==ch){   //growing the window 
                  flips++ ;
               }

               while(flips>k && start<=end){  // shrinking the window
                    if(s.charAt(start)==ch){
                        flips--;
                    }
                    start++ ;
               }


               ans = Math.max(ans , end-start+1); // computing the answer
               end++ ;
           }
           return ans ; 
     }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int k = sc.nextInt();
        sc.nextLine();
        String s = sc.nextLine();
         int b = maxString(k , s , 'b');
         int a = maxString(k , s , 'a');
         if(b>=a){
            System.out.println(b);
         }
         else{
            System.out.println(a);
         }
    }
}
