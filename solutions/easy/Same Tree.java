// Title: Same Tree
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/same-tree/

            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {

            return false;
        }
    }

        return (isSameTree(p.left, q.left) &&
                isSameTree(p.right, q.right));
}
        if (p == null && q == null) {
        
    public boolean isSameTree(TreeNode p, TreeNode q) {
class Solution {
