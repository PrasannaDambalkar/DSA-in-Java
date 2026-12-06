// Title: Successful Pairs of Spells and Potions
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/successful-pairs-of-spells-and-potions/

        while (left < right) {

            int mid = (left + right) / 2;

            if ((long) num * potions[mid] >= success) {
                right = mid;
            } else if ((long) num * potions[mid] < success) {
                left = mid + 1;
            }

        int right = potions.length - 1;

        int left = 0;

        }
            return potions.length;
        if ((long) num * potions[potions.length-1] < success) {
