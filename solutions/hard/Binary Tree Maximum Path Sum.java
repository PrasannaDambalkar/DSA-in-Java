// Title: Binary Tree Maximum Path Sum
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/binary-tree-maximum-path-sum/

    public int sum(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int leftsum = sum(root.left);
        int rightsum = sum(root.right);

        maxi = Math.max(maxi, leftsum + rightsum + root.val);

        return root.val + Math.max(leftsum, rightsum);

    }


        leftsum = Math.max(0, leftsum);
        rightsum = Math.max(0, rightsum);
}
