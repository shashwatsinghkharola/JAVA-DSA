import java.util.Arrays;
import java.util.Scanner;

public class BusyMan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t--> 0) {
            int n = sc.nextInt();
            Pair arr[] = new Pair[n];
            for(int i = 0 ; i<arr.length ; i++){
                int s = sc.nextInt() ; 
                int e = sc.nextInt() ; 
                arr[i] = new Pair(s, e) ; 
            } 

            Arrays.sort(arr , (a, b)-> a.end - b.end);
           
            int cnt = 1 ; 
            int end = arr[0].end ; 
            for(int i =1 ; i< arr.length ; i++){
                if(end <= arr[i].start){
                    cnt++ ; 
                    end = arr[i].end ; 
                }
            }

            System.out.println("ANS " + cnt) ; 

        }
    }
}

class Pair {
    int start;
    int end;

    Pair(int start, int end) {
        this.start = start;
        this.end = end;
    }
}