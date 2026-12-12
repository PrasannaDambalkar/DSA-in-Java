// Title: Final Prices With a Special Discount in a Shop
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/


        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && prices[i] <= prices[st.peek()]) {

            }
                ans[st.peek()] = prices[st.peek()] - prices[i];



            st.push(i);
                st.pop();
        }

        return ans;

