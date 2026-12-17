// Title: Daily Temperatures
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/daily-temperatures/

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        int n = temperatures.length;
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {

        }
            while (!st.isEmpty() && temperatures[i] > temperatures[st.peek()]) {

                ans[st.peek()] = i - st.peek();
            }
                st.pop();

            st.push(i);


        Stack<Integer> st = new Stack<>();
