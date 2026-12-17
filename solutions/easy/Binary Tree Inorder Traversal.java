// Title: Binary Tree Inorder Traversal
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/binary-tree-inorder-traversal/

        inorder(root, ans);

        return ans;

    }

    public void inorder(TreeNode root, List<Integer> ans) {

        if (root == null) {
            return;
        }

        inorder(root.left, ans);

        ans.add(root.val);

        inorder(root.right, ans);

    }

}
