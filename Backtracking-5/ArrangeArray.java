import java.util.Arrays;

public class ArrangeArray {

    static void arrange(int arr[]){
        int item = arr[arr.length-1] ;
        int idx = 0 ; 
        for(int i = 0 ; i<arr.length-1 ; i++){
            if(arr[i]<=item){
                int temp = arr[idx];
                arr[idx] = arr[i] ;
                arr[i] = temp ;
                idx++ ;
            }
        }
    
        int temp = arr[arr.length-1] ; 
        arr[arr.length -1]= arr[idx] ;
        arr[idx] = temp ;
        
         
    }
    public static void main(String[] args) {
        int arr[] = {4,6,7,4,8,9};
        arrange(arr);
        System.out.println(Arrays.toString(arr));
    }
}
