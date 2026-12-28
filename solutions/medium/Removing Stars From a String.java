// Title: Removing Stars From a String
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/removing-stars-from-a-string/

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);


            if (ch != '*') {
                sb.append(ch);
            } else {

            }
                if (sb.length() != 0) {

                    sb.deleteCharAt(sb.length()-1);
                }
        }

    }

        return sb.toString();
}
