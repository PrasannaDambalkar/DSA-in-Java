// Title: Ugly Number III
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/ugly-number-iii/

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count >= n) {
                right = mid;
            } 
            else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    public long gcd(long a, long b) {
