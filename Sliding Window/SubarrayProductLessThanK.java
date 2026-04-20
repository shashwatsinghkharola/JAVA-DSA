public class SubarrayProductLessThanK {

    static int count(int arr[] , int k){
         int n = arr.length ;
         int count = 0 ; 
         int p = 1 ;
         int j = 0 ;
         int i = 0 ;
            while(j<arr.length && i<=j){
              p *=arr[j];
              while(p>=k  && i<=j){
                  p/=arr[i];
                  i++;
                }
              if(p<k){
                count += j-i+1 ; 
              }
             j++;
         }
         return count ;
    }
    public static void main(String[] args) {
        int arr[] = {10,5,2,6};
        int k = 100 ;
        System.out.println(count(arr , k));
    }
}
