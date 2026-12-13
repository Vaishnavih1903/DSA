class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            
           if(i%2==0){
            sb.append(s.charAt(i));
           }else {
                char cah = s.charAt(i - 1);
                int digit = s.charAt(i) - '0';

                char next = (char)(cah + digit);
                sb.append(next);
            }


        }
        return sb.toString();
    }
}