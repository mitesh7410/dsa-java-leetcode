class Solution {
    public String reversePrefix(String word, char ch) {
        if(word.indexOf(ch)==-1) return word;
        int n = word.length();
        int i = 0;
        String str = "";
        for(i=0;i<n;i++){
            if(i>0&&word.charAt(i-1)==ch){
                break;
            }
            str = word.charAt(i)+str;
        }
        for(int j = i;j<n;j++){
            str+=word.charAt(j);
        }
        return str;
    }
}