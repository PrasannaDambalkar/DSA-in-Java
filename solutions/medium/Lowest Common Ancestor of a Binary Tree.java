// Title: Lowest Common Ancestor of a Binary Tree
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/

        
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        if (root == p || root == q || root == null) {

            return root;
        }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
 * }
 *     TreeNode(int x) { val = x; }
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left == null) {
            return right;
        } else if (right == null) {
            return left;
        } else {
            return root;
        }
