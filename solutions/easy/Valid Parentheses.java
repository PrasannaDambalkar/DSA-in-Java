// Title: Valid Parentheses
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/valid-parentheses/

                    return false;
                }

                if (ch == ']' && top != '[') {
                    return false;
                }

            }

        }

    }

        return st.isEmpty();
}
