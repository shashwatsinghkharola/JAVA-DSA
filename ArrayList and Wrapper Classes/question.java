import java.util.ArrayList;
import java.util.Collections;

public class question {

    static ArrayList<Integer> add(int arr1[] , int arr2[]){
        int n = arr1.length-1 ;
        int m = arr2.length-1 ;
        int add = 0 ;
        int carry = 0 ;
        ArrayList<Integer> l = new ArrayList<>();
        while(n>=0 && m>=0){
           
              if(n>=0 && m>=0){
                   add = arr1[n]+arr2[m]+carry;
                     l.add(add%10);
                     carry = add/10;
              }
              n--;
              m--;
        }
        while(n>=0){
            add = arr1[n]+carry;
            l.add(add%10);
            carry = add/10;
            n--;
        }
        while(m>=0){
            add = arr2[m]+carry;
            l.add(add%10);
            carry = add/10;
            m--;
        }
        if(carry>0){
            l.add(carry);
        }
        Collections.reverse(l);
        return l ;
    }
    public static void main(String[] args) {
        int arr1[]= {1,2,3};
        int arr2[]= {9,9};
        System.out.println(add(arr1 , arr2));
    }
}
