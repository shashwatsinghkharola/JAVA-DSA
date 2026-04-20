import java.util.Scanner;

public class AlexGoesShopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt() ;
        int items[] = new int[n];
        
        
        for(int i = 0 ; i<n ; i++){
            items[i] = sc.nextInt();
        }
        int queries = sc.nextInt();
        while (queries>0) {
            int amount = sc.nextInt();
            int  k = sc.nextInt() ;                     //100 200 400 100
            int spend = 0 ; 
            int itemsBought = 0 ;
            for(int i = 0 ; i<2*n ; i++){
                spend+=items[i];
                if(spend==amount){
                   itemsBought++ ;
                   spend = 0 ;
                }
                if(spend>amount){
                    spend = 0 ;
                }
            }
            if(itemsBought>= k){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
            queries--;
        }
    }
}
