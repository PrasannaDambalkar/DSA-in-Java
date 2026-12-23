// Title: Total Appeal of A String
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/total-appeal-of-a-string/

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 0; i < s.length(); i++) {

            int ch = s.charAt(i) - 'a';


            temp += i - last[ch];

            last[ch] = i;

            ans += temp;

        long temp = 0;
        long ans = 0;
        
    public long appealSum(String s) {
class Solution {
