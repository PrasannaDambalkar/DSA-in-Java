// Title: All Nodes Distance K in Binary Tree
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/

        Queue<TreeNode> q = new LinkedList<>();
        HashSet<TreeNode> visited = new HashSet<>();
        findparent(root, null);


        q.add(target);
        visited.add(target);

        int level = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            if (level == k) {
                break;
            }

            for (int i = 0; i < size; i++) {

