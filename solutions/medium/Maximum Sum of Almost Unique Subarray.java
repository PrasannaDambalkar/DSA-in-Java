// Title: Maximum Sum of Almost Unique Subarray
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-sum-of-almost-unique-subarray/


                prefix -= nums.get(left);

                left++;
            }

            if (right - left + 1 == k) {

                if (map.size() >= m) {

                    ans = Math.max(ans, prefix);

                }
            }
        }

        return ans;
