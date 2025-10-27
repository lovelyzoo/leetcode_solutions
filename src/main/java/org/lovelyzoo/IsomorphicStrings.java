package org.lovelyzoo;

import java.util.HashMap;
import java.util.Map;

// 205. Isomorphic Strings
public class IsomorphicStrings {
    public boolean isIsomorphic(String s, String t) {

        Map<Character, Character> characterMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            Character sChar = s.charAt(i);
            Character tChar = t.charAt(i);
            Character currentValue = characterMap.get(sChar);

            if (currentValue == null) {
                if (characterMap.containsValue(tChar)) {
                    return false;
                }
                characterMap.put(sChar, tChar);
            } else if (tChar != currentValue) {
                return false;
            }
        }

        return true;
    }
}
