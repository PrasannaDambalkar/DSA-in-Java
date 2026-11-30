// Title: Length of Longest Subarray With at Most K Frequency
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/

            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            while (map.get(nums[right]) > k) {

                map.put(nums[left], map.get(nums[left]) - 1);


        for (int right = 0; right < nums.length; right++) {

        int ans = 0;
        int left = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        
    public int maxSubarrayLength(int[] nums, int k) {
class Solution {
