public class Generic_demo {
    
    public static void main(String[] args) {
        Integer arr[] = {1,45,6,7,8} ; 
        Display(arr) ; 
        String arr1[] = {"Ram" , "Raj" , "Pankaj"} ; 
        Display(arr1) ;
    }

    public static <T>  void Display(T arr[]){
        for(int i = 0 ; i<arr.length ; i++){
           System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
