// Title: Separate Black and White Balls
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/separate-black-and-white-balls/

        
        long ans = 0;
        long ones = 0;

        for (int i = 0; i < s.length(); i++) {

        }
            if (s.charAt(i) == '1') {

                ones++;
            } else {
                ans += ones;
            }

        return ans;

