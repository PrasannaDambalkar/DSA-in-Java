// Title: Second Largest Digit in a String
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/second-largest-digit-in-a-string/

    public int secondHighest(String s) {
        
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {

        }
            char ch = s.charAt(i);


            if (ch - '0' < 10 && ch - '0' >= 0) {
                list.add(ch - '0');
            }

        ArrayList<Integer> unique = new ArrayList<>(new LinkedHashSet<>(list));

        if (unique.size() < 2) {
            return -1;
        }

        Collections.sort(unique);

