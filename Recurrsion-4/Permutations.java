public class Permutations {
       static int count = 0 ; 
    public static void arrangements(String s , String ans ){
          if(s.length()==0){
             System.out.println(ans);
             count++ ;
             return ;
          }
          for(int i = 0 ; i<s.length() ; i++){
              String left = s.substring(0, i);
              String right = s.substring(i+1);
              if(!s.substring(i+1).contains(Character.toString(s.charAt(i))))
              arrangements(left+right , ans+s.charAt(i) );
          }
    }
    public static void main(String[] args) {
         String s = "abca" ;
         arrangements(s , ""  );
         System.out.println(count);
    }
}
