class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        for(int i=1;i<n;i+=2){
            int a = s.charAt(i-1)+s.charAt(i)-'0';
            sb.setCharAt(i, (char)(a));
            
        }
        return sb.toString();
    }
}