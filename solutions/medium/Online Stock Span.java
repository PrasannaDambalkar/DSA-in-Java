// Title: Online Stock Span
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/online-stock-span/

            ans += len.pop();
            prices.pop();
        }

        prices.push(price);
        len.push(ans);

        return ans;

    }
}
        while (!prices.isEmpty() && price >= prices.peek()) {
        
        int ans = 1;

    public int next(int price) {

