// Title: Diameter of Binary Tree
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/diameter-of-binary-tree/

        return height;

    }

    public int diameter(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int left = diameter(root.left);
        int right = diameter(root.right);

        height = Math.max(height, right + left);

        return Math.max(left, right) + 1;

    }


