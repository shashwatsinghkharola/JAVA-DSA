import java.util.ArrayList;
import java.util.List;

public class CoinPermutations {
     static void permutations(int arr[] ,int sum ,   List<Integer> l ,  List<List<Integer>> ans ){
        if(sum==0){
           ans.add(new ArrayList<>(l));
           return ;
        } 
      
        for(int i = 0 ; i<arr.length ; i++){
            if(sum>=arr[i]){
            l.add(arr[i]) ;
            permutations(arr, sum-arr[i],  l , ans );
               l.remove(l.size()-1);
            }
        
          
            
        }
     }
    public static void main(String[] args) {
        int arr[] = {1,3,2,5};
        int sum = 4 ; 
        List<Integer> l = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
         permutations(arr , sum  ,   l , ans ) ;
        System.out.println(ans) ;
    }
}