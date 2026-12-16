// Title: Maximal Rectangle
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/maximal-rectangle/

        int ans = 0;

        for (int i = 0; i <= n; i++) {

            while (!st.isEmpty() && (i == n || mat[i] < mat[st.peek()])) {

                int mid = st.pop();

                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                ans = Math.max(ans, (right - left - 1) * mat[mid]);

            }

            st.push(i);

        }

        return ans;
