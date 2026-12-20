package HashingALLTypesOf_problems;

public class ValidAnagram {
    // Approach 1: Brute force, time complexity is O(n^2)
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        } // <-- Close the if block here

        boolean[] visted = new boolean[t.length()];
        for (int i = 0; i < s.length(); i++) {
            boolean found = false;
            for (int j = 0; j < t.length(); j++) {
                // <-- Add '!' before visted[j]
                if (s.charAt(i) == t.charAt(j) && !visted[j]) {
                    visted[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }
}

