import java.util.Arrays;
import java.util.Scanner;

public class AggressiveCow {

    static boolean isPossible(int nos , int noc , int stalls[] , int mid){
           int cow = 1 ;
           int pos = stalls[0];
           for(int i = 1 ; i<nos ; i++){
                if(stalls[i]-pos>=mid){
                    pos = stalls[i];
                    cow++ ;
                }
           }
           if(cow == noc)return true ;

        return false ;   
    }

      static int minimumDistance(int nos , int noc , int stalls[]){
            int lo = 1 ;
            int hi = stalls[nos-1] - stalls[0];
            int ans = 0 ;
            while (lo<=hi) {
                int mid = lo + (hi-lo)/2 ;
                if(isPossible(nos , noc , stalls , mid)){
                    ans = mid ;
                    lo = mid+1 ;
                }
                else{
                    hi = mid-1 ;
                }
            }
           return ans ; 
      }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-->0){
        int nos = sc.nextInt();
        int noc = sc.nextInt();
        int stalls[] = new int[nos];
        for(int i = 0 ; i<nos ; i++){
            stalls[i] = sc.nextInt() ;
        }
        Arrays.sort(stalls);
        System.out.println(minimumDistance(nos , noc ,stalls));
       
    }
    }
}
