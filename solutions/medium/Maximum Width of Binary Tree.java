// Title: Maximum Width of Binary Tree
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-width-of-binary-tree/

                TreeNode node = p.getKey();

                long idx = p.getValue() - min;

                if (i == 0) {
                    first = idx;
                }

                if (i == size - 1) {
                    last = idx;
                }

                if (node.left != null) {
                    q.add(new Pair<>(node.left, 2*idx+1));
                }

                if (node.right != null) {
                    q.add(new Pair<>(node.right, 2*idx+2));
                }

