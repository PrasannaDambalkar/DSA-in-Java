// Title: Replace Elements in an Array
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/replace-elements-in-an-array/

            int y = operations[i][1];

        for (int i = 0; i < operations.length; i++) {

            int x = operations[i][0];
            int index = map.get(x);

            nums[index] = y;

            map.put(y, index);

        }

        return nums;

    }
}
