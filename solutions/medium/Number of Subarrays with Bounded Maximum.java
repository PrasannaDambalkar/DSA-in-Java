// Title: Number of Subarrays with Bounded Maximum
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/


            if (nums[i] >= left && nums[i] <= right) {
                valid = i;
            }
            }

            ans += Math.max(0, valid - start);

        }

        return ans;
                start = i;
            if (nums[i] > right) {


    }
}
