// Title: Largest Rectangle in Histogram
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/largest-rectangle-in-histogram/

                int right = i;
                int left = st.isEmpty() ? -1 : st.peek();

            while (!st.isEmpty() && (i == n || heights[i] < heights[st.peek()])) {

                int mid = st.pop();

                ans = Math.max(ans, (right - left - 1)*heights[mid]);


        for (int i = 0; i <= n; i++) {

            }

            st.push(i);

        }

        return ans;

