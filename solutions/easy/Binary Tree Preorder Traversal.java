// Title: Binary Tree Preorder Traversal
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/binary-tree-preorder-traversal/

    }


        return ans;

    public void preorder(TreeNode root, List<Integer> ans) {

        if (root == null) {
            return;
        }


        ans.add(root.val);

        preorder(root.left, ans);

        preorder(root.right, ans);
        preorder(root, ans);

        List<Integer> ans = new ArrayList<>();
