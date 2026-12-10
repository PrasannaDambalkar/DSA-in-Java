// Title: Next Greater Element II
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/next-greater-element-ii/


            if (i < n) {
                if (!st.empty()) {
                    ans[i] = st.peek();
                }
            }

            st.push(num);

        }

        return ans;

    }
}
