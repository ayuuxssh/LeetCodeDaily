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
    public TreeNode invertTree(TreeNode root) {
        if(root == null)
        {
            return root;
        }
     return invertTreeh(root);
    }
    private TreeNode invertTreeh(TreeNode root)
    {
        if(root==null || root.left == null && root.right==null )
        {
            return root;
        }
        TreeNode left = invertTreeh(root.left);
        TreeNode right = invertTreeh(root.right);
        TreeNode x = root.left;
        root.left = root.right;
        root.right =x;

        return root;
    }
}