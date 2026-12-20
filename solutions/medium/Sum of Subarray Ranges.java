// Title: Sum of Subarray Ranges
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/sum-of-subarray-ranges/


                mid = s.pop();

                left = s.isEmpty() ? -1 : s.peek();
                right = i;

                maxi += (long) nums[mid] * (mid - left) * (right - mid);

            }

            s.push(i);

        }

        return maxi - mini;

    }
}
