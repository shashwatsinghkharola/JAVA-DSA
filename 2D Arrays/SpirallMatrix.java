public class SpirallMatrix {

    static void spiral(int arr[][]){
         int minr = 0 ;
         int maxr = arr.length-1 ;
         int minc = 0 ; 
         int maxc = arr[0].length-1 ;
         int totalElement = arr.length*arr[0].length ;
         int count = 0;
         
         while(count<totalElement){
            for(int i = minc ; i<=maxc && count<totalElement ; i++ ){
                System.out.print(arr[minr][i]+" ");
                count++ ;
            }
          
            minr++ ;
            for(int i = minr ; i<=maxr && count<totalElement ; i++){
                   System.out.print(arr[i][maxc]+" ");
                   count++ ;
            }
       
            maxc--;
            for(int i = maxc ; i>=minc && count<totalElement; i--){
                System.out.print(arr[maxr][i]+" ");
                count++ ;
            }
     
            maxr-- ;
            for(int i = maxr ; i>=minr && count<totalElement ; i-- ){
                  System.out.print(arr[i][minc]+" ");
                  count++ ;
            }
        
             minc++ ;
         }
    }
    public static void main(String[] args) {
        int arr[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        spiral(arr);
    }
}