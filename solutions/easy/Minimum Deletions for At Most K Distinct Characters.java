// Title: Minimum Deletions for At Most K Distinct Characters
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        if (map.size() <= k) {
            return 0;
        }

        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);

        for (int i = 0; i < freq.size() - k; i++) {

        int ans = 0;
        for (char c : s.toCharArray()) {

        HashMap<Character, Integer> map = new HashMap<>();
        
    public int minDeletion(String s, int k) {
class Solution {
