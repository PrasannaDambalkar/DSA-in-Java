// Title: Maximum Product of Three Elements After One Replacement
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/

    public long maxProduct(int[] nums) {
        
        Arrays.sort(nums);


        long a = nums[0];
        int n = nums.length;
        long b = nums[1];

        long c = nums[n-2];
        long d = nums[n-1];

        long x = 100000;

        return Math.max(a*b*x, Math.max(c*d*x, -a*d*x));

