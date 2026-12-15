class Solution {
    public char shift(char c, char d) {
        return (char)(c+(d-'0'));

    }
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb = new StringBuilder(s);
        for(int i=0;i<n;i++) {
            if(i%2!=0) {
                sb.setCharAt(i,shift(sb.charAt(i-1),sb.charAt(i)));
            }
        }
        return sb.toString();
    }
}