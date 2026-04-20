import java.util.Arrays;

public class QuickSort {

    static int partitioning(int arr[] , int si , int ei){
        int item = arr[ei];
        int idx = si ; 
        for(int i = si ; i<ei ; i++){
            if(item>=arr[i]){
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i] = temp ;
                idx++ ;
            }
        }

        int temp = arr[idx];
        arr[idx] = arr[ei];
        arr[ei] = temp ;

        return idx ;
    }

    static void sort(int arr[] , int si , int ei){
        if(ei<=si){
            return ; 
        }
         int idx = partitioning(arr , si , ei);
         sort(arr, si , idx-1);
         sort(arr, idx+1, ei);
    }
    public static void main(String[] args) {
        int arr[] = {3,2,5,11,4};
        sort(arr , 0 , arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
