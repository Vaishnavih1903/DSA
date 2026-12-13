
class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (i % 2 == 0) {
                sb.append(ch);
            } else {
                char next = (char)(s.charAt(i - 1) + (ch - '0'));
                sb.append(next);
            }
        }

        return sb.toString();
    }
}
