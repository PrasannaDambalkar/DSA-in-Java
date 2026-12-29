// Title: Find Bottom Left Tree Value
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/find-bottom-left-tree-value/

                node = q.poll();

            for (int i = size-1; i >= 0; i--) {

                if (node.right != null) {
                    q.add(node.right);
                }

            }


                if (node.left != null) {
                    q.add(node.left);
                }
        }

        return node.val;

    }

            int size = q.size();

        while (!q.isEmpty()) {
