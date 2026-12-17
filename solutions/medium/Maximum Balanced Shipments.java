// Title: Maximum Balanced Shipments
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-balanced-shipments/

class Solution {
    public int maxBalancedShipments(int[] weight) {
        
        int maxi = 0;

        for (int i = 0; i < weight.length; i++) {

        }

            maxi = Math.max(maxi, weight[i]);


            if (maxi > weight[i]) {
                ans++;
            }
                maxi = 0;
        int ans = 0;

        return ans;
