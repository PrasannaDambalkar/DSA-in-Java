// Title: Max Number of K-Sum Pairs
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/max-number-of-k-sum-pairs/

        while (left < right) {

            if (nums[left] + nums[right] == k) {
                left++;
            } else if (nums[left] + nums[right] < k) {
                right--;
                left++;
            } else {
                right--;
            }

        }
                ans++;

        return ans;

