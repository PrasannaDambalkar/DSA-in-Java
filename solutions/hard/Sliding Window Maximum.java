// Title: Sliding Window Maximum
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/sliding-window-maximum/

            dq.offerLast(i);

            }

            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }
                dq.pollFirst();
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {

        for (int i = 0; i < n; i++) {

        Deque<Integer> dq = new ArrayDeque<>();

            if (i >= k - 1) {
                ans[i - k + 1] = nums[dq.peekFirst()];
            }

        }

