/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    PriorityQueue<Map.Entry<Integer,Integer>> pq  = new PriorityQueue<>((a,b)->Integer.compare(b.getValue(),a.getValue()));
    Map<Integer,Integer> map = new HashMap<>();
    int dfs(TreeNode root){
        if(root==null) return 0;
       int left = dfs(root.left);
       int right = dfs(root.right);
       int sum = left+right+root.val;
       map.put(sum,map.getOrDefault(sum,0)+1);
       return sum;
       
    }
    public int[] findFrequentTreeSum(TreeNode root) {
        dfs(root);
         pq.addAll(map.entrySet());

        List<Integer> li = new ArrayList<>();

        int max = pq.peek().getValue();

        while(!pq.isEmpty() && pq.peek().getValue() == max) {
            li.add(pq.poll().getKey());
        }

        int[] ans = new int[li.size()];

        for(int i = 0; i < li.size(); i++) {
            ans[i] = li.get(i);
        }

        return ans;
    
    }
}