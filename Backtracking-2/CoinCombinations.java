import java.util.ArrayList;
import java.util.List;

public class CoinCombinations {
         static void combinations(int arr[] ,int sum ,   List<Integer> l ,  List<List<Integer>> ans , int idx){
        if(sum==0){
           ans.add(new ArrayList<>(l));
           return ;
        } 
      
        for(int i = idx ; i<arr.length ; i++){
            if(sum>=arr[i] ){
            l.add(arr[i]) ;
          
            combinations(arr, sum-arr[i],  l , ans , i );
           
               l.remove(l.size()-1);
            }
        
          
            
        }
     }
    public static void main(String[] args) {
        int arr[] = {1,3,2,5};
        int sum = 4 ; 
        List<Integer> l = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
     
         combinations(arr , sum  ,   l , ans , 0 ) ;
        System.out.println(ans) ;
}
}
