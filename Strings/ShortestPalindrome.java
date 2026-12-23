
/*
 * Problem: Shortest Palindrome
 *
 * Approach: KMP (Knuth-Morris-Pratt) Algorithm
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Explanation:
 * 1. Reverse the given string.
 * 2. Create a combined string: s + "#" + reverse(s).
 * 3. Build the LPS (Longest Prefix Suffix) array using KMP.
 * 4. The last LPS value gives the length of the
 *    longest palindromic prefix.
 * 5. Add the remaining reversed characters to the
 *    beginning of the original string.
 */

class ShortestPalindrome {
    public String shortestPalindrome(String s) {

        String rev = new StringBuilder(s).reverse().toString();

        String temp = s + "#" + rev;

        int n = temp.length();

        int[] lps = new int[n];

        int len = 0;
        int i = 1;

        while (i < n) {

            if (temp.charAt(i) == temp.charAt(len)) {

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

        int longest = lps[n - 1];

        String add = rev.substring(0, s.length() - longest);

        return add + s;
    }
}
