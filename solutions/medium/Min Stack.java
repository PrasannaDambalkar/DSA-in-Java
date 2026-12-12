// Title: Min Stack
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/min-stack/

    }
        
    public void pop() {
    
        if (!mini.isEmpty() && st.peek().equals(mini.peek())) {
            mini.pop();
        }
        st.pop();
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
    }

        }
