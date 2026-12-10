// Title: Implement Queue using Stacks
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/implement-queue-using-stacks/

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.peek();
    }
    
    public boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
