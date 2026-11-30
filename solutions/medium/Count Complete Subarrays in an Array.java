// Title: Count Complete Subarrays in an Array
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/count-complete-subarrays-in-an-array/


                map.put(nums[left], map.get(nums[left]) - 1);
                
                ans += nums.length - right;
                if (map.get(nums[left]) == 0) {
                    map.remove(nums[left]);
                }

                left++;

            }


        }

        return ans;

