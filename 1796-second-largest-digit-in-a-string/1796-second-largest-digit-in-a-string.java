class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second=-1;
     
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                if(first<(ch-'0')){
                     second=first;
                    first=ch-'0';
                   
                }

                if((ch-'0')>second && (ch-'0')!=first){
                    second=ch-'0';
                }
            }
        }
        
        
        
       return second;
    }
}