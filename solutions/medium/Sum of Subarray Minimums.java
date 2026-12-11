// Title: Sum of Subarray Minimums
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/sum-of-subarray-minimums/

                int left = st.isEmpty() ? -1 : st.peek();
            while (!st.isEmpty() && (i == n || arr[st.peek()] >= arr[i])) {

                int mid = st.pop();


        for (int i = 0; i <= n; i++) {

                int right = i;

                long count = (long)(mid - left) * (right - mid);

                ans = (ans + count*arr[mid]) % mod;

        Stack<Integer> st= new Stack<>();

