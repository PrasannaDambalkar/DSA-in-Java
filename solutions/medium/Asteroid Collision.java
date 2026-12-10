// Title: Asteroid Collision
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/asteroid-collision/

                    break;
                } else {
                    alive = false;
                    break;
                }

            }

            if (alive) {
                    alive = false;
                    st.pop();
                } else if (st.peek() == -num) {
                    st.pop();
                if (st.peek() < -num) {

            while (!st.isEmpty() && st.peek() > 0 && num < 0) {

