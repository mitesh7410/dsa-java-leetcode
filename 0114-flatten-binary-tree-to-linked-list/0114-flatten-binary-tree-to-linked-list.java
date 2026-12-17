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
    void preO(TreeNode root, List<TreeNode> li){
        if(root==null){ 
            return;
        }
        li.add(root);
        preO(root.left, li);
        preO(root.right, li);
    }
    public void flatten(TreeNode root) {
        List<TreeNode> li = new ArrayList<>();
        preO(root,li);
        
        TreeNode dummy = new TreeNode(0);
        TreeNode head = dummy;
        int n = li.size();
        for(int i=0;i<n;i++){
            head.right = li.get(i);
            head.left=null;
            head=head.right;
            
            
        }
    }
}