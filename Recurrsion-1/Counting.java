public class Counting {

    static void count_1(int n){
        if(n==0){
            return ;
        }
        System.out.println(n);
        count_1(n-1);
    }
    static void count_2(int n){
        if(n==0)return ;
         
        count_2(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        int n = 5 ; 
        // count_1(n);
        count_2(n);
    }
}
