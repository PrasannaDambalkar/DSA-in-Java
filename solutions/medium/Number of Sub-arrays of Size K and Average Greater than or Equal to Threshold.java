// Title: Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/

        if (avg >= threshold) {

        long avg = sum / k;

        }
            ans++;
        }

        for (right = k; right < arr.length; right++) {

            sum -= arr[left];
            left++;
            sum += arr[right];

            avg = sum / k;

            if (avg >= threshold) {
