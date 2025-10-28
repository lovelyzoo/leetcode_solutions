package org.lovelyzoo;

import java.util.HashMap;
import java.util.Map;

/**
 * 290. Word Pattern
 */
public class WordPattern {
    private Map<Character, String> characterWordMap = new HashMap<>();

    public boolean wordPattern(String pattern, String s) {

        String[] words = s.split(" ");
        if (words.length != pattern.length()) {
            return false;
        }

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            Character currentCharacter = pattern.charAt(i);
            String mappedWord = characterWordMap.get(currentCharacter);
            if (mappedWord == null) {
                if (characterWordMap.containsValue(word)) {
                    return false;
                }
                characterWordMap.put(currentCharacter, word);
            } else if(!word.equals(mappedWord)) {
                return false;
            }
        }

        return true;
    }
}
