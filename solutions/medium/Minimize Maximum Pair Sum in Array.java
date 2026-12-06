// Title: Minimize Maximum Pair Sum in Array
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/


        while (left < right) {
            ans = Math.max(ans, nums[left] + nums[right]);



            left++;
            right--;
        }

    }

        return ans;
}
