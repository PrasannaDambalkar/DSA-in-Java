// Title: Flatten Binary Tree to Linked List
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/flatten-binary-tree-to-linked-list/

    public void flatten(TreeNode root) {
        
        if (root == null) {


    TreeNode prev = null;
            return;
        }

        flatten(root.right);

    }
        flatten(root.left);

        root.right = prev;
        root.left = null;

        prev = root;
}
