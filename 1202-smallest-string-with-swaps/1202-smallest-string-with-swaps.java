class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++)
            adj.add(new ArrayList<>());

        for(List<Integer> li : pairs) {
            int a = li.get(0);
            int b = li.get(1);

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        boolean[] vis = new boolean[n];
        char[] ans = s.toCharArray();

        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, adj, vis, indices);

                for(int idx : indices)
                    chars.add(s.charAt(idx));

                Collections.sort(indices);
                Collections.sort(chars);

                for(int j = 0; j < indices.size(); j++)
                    ans[indices.get(j)] = chars.get(j);
            }
        }

        return new String(ans);
    }

    public void dfs(int node, List<List<Integer>> adj, boolean[] vis, List<Integer> indices) {
        vis[node] = true;
        indices.add(node);

        for(int next : adj.get(node)) {
            if(!vis[next])
                dfs(next, adj, vis, indices);
        }
    }
}