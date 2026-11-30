// Title: Continuous Subarrays
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/continuous-subarrays/


            while (map.lastKey() - map.firstKey() > 2) {
                map.put(nums[left], map.get(nums[left]) - 1);

                if (map.get(nums[left]) == 0) {
                    map.remove(nums[left]);
                }

            }


                left++;
            ans += right - left + 1;


            map.put(num, map.getOrDefault(num, 0) + 1);

