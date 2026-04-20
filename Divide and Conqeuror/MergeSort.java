import java.util.Arrays;

public class MergeSort {


    static int[] MergeTwoSortedArray(int a1[] , int a2[]){
           int ans[] = new int[a1.length + a2.length] ;
           int i = 0 ; 
           int j = 0 ; 
           int k = 0 ; 
           while(i<a1.length && j<a2.length){
                if(a1[i]<a2[j]){
                   ans[k] = a1[i] ;
                    i++ ;
                }
                else{
                    ans[k] = a2[j];
                    j++;
                }

                k++ ; 
               
           }
           while(i<a1.length){
               ans[k] = a1[i];
               i++;
               k++;
           }

           while(j<a2.length){
               ans[k] = a2[j];
               k++ ;
               j++ ;
           }

           return ans ;
    }

    static int[] sort(int arr[] , int si , int ei){

        if(si==ei){
           return new int[]{arr[ei]};
        }

        int mid = (si+ei)/2 ;
            
        int a1[] = sort(arr ,si, mid);
        int a2[] = sort(arr, mid+1, ei);

        return MergeTwoSortedArray( a1 , a2);
    }
    public static void main(String[] args) {
        int arr[] = {5,1,3,2,4};
        int ans[] = sort(arr , 0 , arr.length-1);
        System.out.println(Arrays.toString(ans));
    }
   
}
