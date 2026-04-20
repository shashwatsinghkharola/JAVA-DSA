public class UpDownPrinting {
    
    static void display(int arr[][]){
          int sc = 0 ;
          int ec = arr[0].length-1 ; 
          int sr  =  0 ;
          int er  = arr.length-1 ;

          while( sc<=ec){
              for(int i = sr ; i<=er ; i++){
                  System.out.print(arr[i][sc]+" ");
              }
              System.out.println();
              sc++ ;
              for(int i = er ; i>=0 ; i--){
                  System.out.print(arr[i][sc]+" ");
              }
              sc++ ;
              System.out.println();

              
          }
    }


  public static void print(int arr[][]){

      int col = arr[0].length ;
      int row = arr.length ; 
      for(int i = 0 ; i<col ; i++){
         if(i%2 == 0 ){
            for(int j = 0 ; j<row ; j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
         }
         else{
               for(int j = row-1 ; j>=0 ; j--){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
         }
      }

  }
    public static void main(String[] args) {
        
        int arr[][] = {{1,2,3,4},  
                       {5,6,7,8},
                      {9,10,11,12},
                      {13,14,15,16},
                      {17,18,19,20}}; 

       display(arr);
         System.out.println();
         print(arr);          
    }
}
