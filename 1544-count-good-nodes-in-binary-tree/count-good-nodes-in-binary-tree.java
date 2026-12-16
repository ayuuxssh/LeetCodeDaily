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
    int count;
    public int goodNodes(TreeNode root) {
        count =0;
        helperGoodNodes(root,Integer.MIN_VALUE);
        return count;
    }
    private void helperGoodNodes(TreeNode root,int maxi)
    {
        if(root == null)
        {
            return;
        }
        maxi = Math.max(maxi,root.val);
        if(root.val>=maxi)
        {
            count++;
        }
        helperGoodNodes(root.left,maxi);
        helperGoodNodes(root.right,maxi);
        
    }
}