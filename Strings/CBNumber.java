import java.util.Scanner;

public class CBNumber {

    public static boolean isCBNumber(long n){
          if(n==1 || n==0)return false ;
           int arr[] = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
          for(int i=0  ; i<arr.length ; i++  ){
             if(n == arr[i]) return true ;
          }
          for(int e : arr){
             if(n%e==0)return false ;
          }
        return true ;  
    }
    
     public static int maxCount(int n ,String s){
          int count = 0 ; 
          boolean isPicked[] = new boolean[n]; 
          for(int len = 1 ; len<=n ; len++){
            for(int j = len ; j<=n ; j++){
                 int i = j-len ;
                
                    if(isCBNumber(Long.parseLong(s.substring(i , j))) && isValid(isPicked, i, j)){
                        for(int t = i ; t<j ; t++){
                            isPicked[t]=true ;
                        }
                        count++ ;
                    }
                 
            }
          }
        return count ;
     }
      public static boolean isValid(boolean arr[] , int i , int j){
           
             for(int s = i ; s<j ; s++ ){
                 if(arr[s]==true)return false ;
             }
             return true ;
      }
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
         int n = sc.nextInt() ;
         sc.nextLine();
        String s = sc.nextLine();
       
        System.out.println(maxCount(n , s));
    }
}
 