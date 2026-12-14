
class Solution {
    int lastval;
    int max = 0;
    int freq = 0;
    List<Integer> li = new ArrayList<>();
    boolean first = true;

    void dfs(TreeNode root) {
        if(root == null) return;

        dfs(root.left);

        if(first) {
            lastval = root.val;
            freq = 1;
            first = false;
        }
        else if(root.val == lastval) {
            freq++;
        }
        else {
            lastval = root.val;
            freq = 1;
        }

        if(freq > max) {
            max = freq;
            li.clear();
            li.add(root.val);
        }
        else if(freq == max) {
            li.add(root.val);
        }

        dfs(root.right);
    }

    public int[] findMode(TreeNode root) {
        dfs(root);

        int[] ans = new int[li.size()];

        for(int i = 0; i < li.size(); i++) {
            ans[i] = li.get(i);
        }

        return ans;
    }
}
