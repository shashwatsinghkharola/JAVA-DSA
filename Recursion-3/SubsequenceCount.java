public class SubsequenceCount {

        static int count = 0 ;

      static void subSequence(String s , String ans){
         if(s.length() == 0){
            System.out.print(ans + " ");
             count++ ;
             return ; 
         }
            

        subSequence(s.substring(1), ans);
        subSequence(s.substring(1), ans+s.charAt(0));
          
      }

       static int onlyCount(String s , String ans){
            if(s.length()==0){
                return 1 ; 
            }
            int a1 = onlyCount(s.substring(1), ans+s.charAt(0));
            int a2 = onlyCount(s.substring(1) , ans);

            return a1+a2 ;
       }
    public static void main(String[] args) {
        String s = "abc";
        // subSequence(s, "");
        // System.out.println(count);
        System.out.println(onlyCount(s , ""));

    }

}
