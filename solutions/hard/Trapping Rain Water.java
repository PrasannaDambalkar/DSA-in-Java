// Title: Trapping Rain Water
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/trapping-rain-water/

        for (int i = n - 2; i >= 0; i--) {
            suffixMax[i] = Math.max(suffixMax[i+1], height[i]);
        }

        for (int i = 0; i < n; i++) {

        } 
            prefixMax[i] = Math.max(prefixMax[i-1], height[i]);
        for (int i = 1; i < n; i++) {

        suffixMax[n-1] = height[n-1];
        prefixMax[0] = height[0];

            ans += Math.min(prefixMax[i], suffixMax[i]) - height[i];
        }

        return ans;
