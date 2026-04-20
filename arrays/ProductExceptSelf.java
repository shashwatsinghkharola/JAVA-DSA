import java.util.Arrays;

public class ProductExceptSelf {

    static int[] productExceptSelf(int arr[]){
        int n = arr.length ;
        int right[] = new int[n];
        int left[] = new int[n];
        left[0] = 1 ;
        for(int i = 1 ; i<n ; i++){
            left[i] = left[i-1]*arr[i-1] ;
        }
        right[n-1] = 1 ;
        for(int i = n-2 ; i>=0 ; i--){
            right[i] = right[i+1]*arr[i+1]; 
        }
        for(int i = 0 ; i<n ; i++){
            left[i] = left[i]*right[i] ; 
        }
       return left ;
    }
    public static void main(String[] args) {
        int arr[] = {-1,1,0,-3,3};
        System.out.println(Arrays.toString(productExceptSelf(arr)));
    }
}
