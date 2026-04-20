public class SearchMatrix_2 {

      static boolean searchMatrix(int arr[][] , int target){
         int nums[] = new int[arr[0].length]; 
         for(int i = 0 ; i<arr.length ; i++){
            for(int j = 0 ; j<arr[0].length ; j++){
                 nums[j] = arr[i][j] ;
            }
            if(find(nums , target)){
                return true ;
            }
         }
         return false ;
      }
      public static boolean find(int arr[] ,int target){
           int lo = 0 ; 
           int hi = arr.length - 1 ;
           while(lo<=hi){
             int mid = lo + (hi-lo)/2 ;
              if(arr[mid]== target){
                 return true ;
              }
              else if(arr[mid]>target){
                  hi = mid -1 ;
              }
              else{
                 lo = mid+1 ;
              }
           }
          return false ; 
      }
       public static boolean stairCaseSearch(int arr[][] , int target){
              int row = 0 ; 
              int col = arr[0].length-1 ;
              while(row<arr.length && col>=0){
                  if(arr[row][col]==target){
                     return true ;
                  }
                  else if(arr[row][col]<target){
                     row++ ;
                  }
                  else{
                     col-- ;
                  }
              }
              return false ;
       }
    public static void main(String[] args) {
        int arr[][] =  {{1,4,7,11,15},
                        {2,5,8,12,19},
                        {3,6,9,16,22},
                        {10,13,14,17,24},
                        {18,21,23,26,30}};
        int target = 5 ;                

          System.out.println(searchMatrix(arr, target)); 
          System.out.println(stairCaseSearch(arr, target));             

    }
}