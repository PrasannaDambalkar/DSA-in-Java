// Title: Minimum Operations to Make Binary Array Elements Equal to One I
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/

                if (nums[i+2] == 0) {

                } else {
                    nums[i+1] = 1;
                if (nums[i+1] == 0) {

            if (nums[i] == 0) {

        for (int i = 0; i < nums.length-2; i++) {
                    nums[i+1] = 0;
                }
                    nums[i+2] = 1;
                } else {

                nums[i] = 1;
                    nums[i+2] = 0;
                }
