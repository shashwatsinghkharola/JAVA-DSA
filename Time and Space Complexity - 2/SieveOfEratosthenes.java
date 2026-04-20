public class SieveOfEratosthenes {

    public static void seiveOfPrime(int n){
        boolean arr[] = new boolean[n+1];
       
       for(int i = 2; i<arr.length ; i++){
            arr[i] = true ;
        }
        
        for(int i = 2 ; i*i<=arr.length ; i++){
            if(arr[i]==true){
                for(int j = 2 ; i*j < arr.length ; j++){
                    arr[i*j] = false ;
                }
            }
        }
        for(int i =  0 ; i<arr.length ; i++){
            if(arr[i] != false){
                System.out.println(i);;
            }
        }
    }
    public static void main(String[] args) {
        seiveOfPrime(100);

    }
}
