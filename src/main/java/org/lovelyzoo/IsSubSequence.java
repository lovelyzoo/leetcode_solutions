package org.lovelyzoo;

/**
 * 392. Is Subsequence
 *
 */
public class IsSubSequence
{
    public boolean isSubsequence(String s, String t) {

        if (s.length() == 0) {
            return true;
        }

        int lastCharIdx = t.indexOf(s.charAt(0));
        if (lastCharIdx < 0) {
            return false;
        }

        for (int i = 1; i < s.length(); i++) {

            if (lastCharIdx >= t.length()) {
                return false;
            }

            int currentCharIdx = t.substring(lastCharIdx + 1).indexOf(s.charAt(i));

            if (currentCharIdx < 0) {
                return false;
            }

            lastCharIdx += currentCharIdx + 1;
        }

        return true;
    }
}
