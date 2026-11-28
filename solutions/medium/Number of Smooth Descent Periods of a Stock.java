// Title: Number of Smooth Descent Periods of a Stock
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/


        for (int right = 1; right < prices.length; right++) {

        }
            if (prices[right-1] == prices[right] + 1) {

                ans += right - left + 1;
            } else {
                ans++;
            }
                left = right;
        long ans = 1;
        int left = 0;

        return ans;

    }
