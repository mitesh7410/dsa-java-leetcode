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
    private List<Integer> li = new ArrayList<>();
    void valid(TreeNode root){
        if(root==null) return;
        valid(root.left);
        li.add(root.val);
        valid(root.right);
    }
    public boolean isValidBST(TreeNode root) {
       valid(root);
       int n = li.size();
       for(int i=1;i<n;i++){
        if(li.get(i-1)>=li.get(i)) return false;
       }
        return true;
    }
}