// Title: K-diff Pairs in an Array
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/k-diff-pairs-in-an-array/

                right++;
            } else {

                ans++;

                int a = nums[left];
                int b = nums[right];

                while (left < nums.length && nums[left] == a) {
                    left++;
                }

                while (right < nums.length && nums[right] == b) {
                    right++;
                }
            }
        }
