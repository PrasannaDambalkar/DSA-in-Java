// Title: Toggle Light Bulbs
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/toggle-light-bulbs/

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < bulbs.size(); i++) {

        }

            if (ans.contains(bulbs.get(i))) {

                ans.remove(bulbs.get(i));
            } else {
                ans.add(bulbs.get(i));
            }

        return ans;

        Collections.sort(ans);
