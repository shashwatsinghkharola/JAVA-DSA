import java.util.Arrays;

public class ReverseArray {

    static void reverse(int arr[]){
        int i = 0 ; 
        int j = arr.length - 1 ;
         while(i<j){
             arr[i] = arr[i]^arr[j] ;
             arr[j] = arr[i]^arr[j] ;
             arr[i] = arr[i]^arr[j] ;
             i++;
             j--;
         }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,5,7,9};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
}
