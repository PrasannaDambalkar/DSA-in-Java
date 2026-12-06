// Title: Maximum Distance Between a Pair of Values
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/

            if (nums1[i] <= nums2[j]) {
                ans = Math.max(ans, j - i);
            } else {
                j++;
                i++;
            }
                if (i > j) {
                    j = i;
                }

        }

        while (i < nums1.length && j < nums2.length) {

        int ans = 0;
        int j = 0;
        int i = 0;
