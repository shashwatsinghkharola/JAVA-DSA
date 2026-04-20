public class SearchingUsingRecurssion {

    static int index(int arr[] , int idx , int key){
        if(idx == arr.length)return -1 ;
        if(arr[idx]==key){
            return idx;
        }
        
        return index(arr, idx+1 , key);
    }
    public static void main(String[] args) {
        int arr[] = {3,2,5,7,5,6,5,15,5};
        int key = 3 ;
        System.out.println(index(arr , 0  , key));
    }
}
