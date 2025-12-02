package org.lovelyzoo;

import java.util.Arrays;

// 242. Valid Anagram
public class ValidAnagram {
    boolean isAnagram(String s, String t) {
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();
        Arrays.sort(sChars);
        Arrays.sort(tChars);

        return new String(sChars).equals(new String(tChars));
    }
}
