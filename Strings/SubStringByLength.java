class SubStringByLength {
    public static void main(String[] args) {
        String s = "83415";
        // for(int len = 1 ; len<=s.length() ; len++){
        //     for(int i = 0 ; i<s.length() ; i++){
        //               if(len+i > s.length()) continue ; 
        //          System.out.println(s.substring(i, len+i));
        //     }
        // }
        for(int len = 1 ; len<=s.length() ; len++){
            for(int j=len ; j<=s.length() ; j++){
                int i = j-len ;
                System.out.println(s.substring(i, j));
            }
        }
    }
}    
