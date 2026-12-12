class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        int n = strs.length;
        String[] str = new String[n];
        boolean[] visited = new boolean[n];

        for(int i=0;i<n;i++){
            char[]arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String s = new String(arr);
            str[i]=s;
        }
        for(int i=0;i<n;i++){
            if (visited[i]) continue;
            String s =  str[i];
            List<String>  li = new  ArrayList<>();
            for(int j=i;j<n;j++){
           
                if(!visited[j] && str[j].equals(s)){
                    li.add(strs[j]);
                    visited[j] = true;
                }
            }
             ans.add(li);
        }
        return ans;
        
    }
}