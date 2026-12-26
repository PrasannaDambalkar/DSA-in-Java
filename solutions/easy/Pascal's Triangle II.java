// Title: Pascal's Triangle II
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/pascal's-triangle-ii/

class Solution {
    public List<Integer> getRow(int rowIndex) {
        
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i <= rowIndex; i++) {

        }

            ans.add(1);

            for (int j = ans.size() - 2; j >= 1; j--) {


            }
                ans.set(j, ans.get(j) + ans.get(j-1));


        return ans;
