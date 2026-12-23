
/*
 * Problem: Longest Happy Prefix
 *
 * Approach: KMP (Knuth-Morris-Pratt) Algorithm
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Explanation:
 * 1. Create an LPS (Longest Prefix Suffix) array.
 * 2. Use two pointers: i and len to compare characters.
 * 3. If characters match, increase len and update lps[i].
 * 4. If characters don't match, use the previous LPS value
 *    to avoid unnecessary comparisons.
 * 5. The last LPS value represents the length of the
 *    longest proper prefix that is also a suffix.
 * 6. Return the longest happy prefix using substring().
 */

class LongestHappyPrefix {
    public String longestPrefix(String s) {

        int n = s.length();

        int[] lps = new int[n];

        int len = 0;
        int i = 1;

        while (i < n) {

            if (s.charAt(i) == s.charAt(len)) {

                len++;
                lps[i] = len;
                i++;

            } else {

                if (len != 0) {

                    len = lps[len - 1];

                } else {

                    lps[i] = 0;
                    i++;
                }
            }
        }

        return s.substring(0, lps[n - 1]);
    }
}

