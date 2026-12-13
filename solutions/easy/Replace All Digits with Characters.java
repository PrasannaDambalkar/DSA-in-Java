// Title: Replace All Digits with Characters
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/replace-all-digits-with-characters/

class Solution {
    public String replaceDigits(String s) {
        
        for (int i = 1; i < s.length(); i += 2) {

            sb.setCharAt(i, (char)(sb.charAt(i-1) + (sb.charAt(i) - '0')));
        }

    }


        return sb.toString();

        StringBuilder sb = new StringBuilder(s);
}
