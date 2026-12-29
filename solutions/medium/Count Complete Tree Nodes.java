// Title: Count Complete Tree Nodes
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/count-complete-tree-nodes/


        }
    }


        return 1 + countNodes(root.left) + countNodes(root.right);
    public int heightleft(TreeNode root) {
        int count = 0;
        while (root != null) {
            count++;
            root = root.left;
        }
        return count;
            return (1 << left) - 1;
        if (left == right) {

        int right = heightright(root);
        int left = heightleft(root);

        }
            return 0;
        if (root == null) {

