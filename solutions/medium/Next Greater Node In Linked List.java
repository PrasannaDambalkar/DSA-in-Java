// Title: Next Greater Node In Linked List
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/next-greater-node-in-linked-list/


        temp = head;

        while (temp != null) {

            while (!st.isEmpty() && temp.val > ans[st.peek()]) {

                ans[st.peek()] = temp.val;
        }
            temp = temp.next;
            ans[i] = temp.val;
        for (int i = 0; i < count; i++) {

        temp = head;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[count];
        count = 0;
