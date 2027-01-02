class Solution {
    public int secondHighest(String s) {
        char[] arr = s.toCharArray();
        int ans = -1;
        int prev = -1;
        int n = arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]>='0'&&arr[i]<='9'){
                int d = arr[i]-'0';
                if(d>ans){
                    prev = ans;
                    ans = d;
                }
                else if(d<ans&&d>prev){
                    prev = d;
                }
            }    
        }

        return prev;
    }
}