package org.lovelyzoo;

import java.util.Arrays;
import java.util.List;

// 151. Reverse Words in a String
public class ReverseWords {
    public String reverseWords(String s) {
        List<String> words = Arrays.asList(s.trim().split("[ ]+")).reversed();

        StringBuilder stringBuilder = new StringBuilder(words.getFirst());
        for (int i = 1; i < words.size(); i++) {
            stringBuilder.append(" ").append(words.get(i));
        }

        return stringBuilder.toString();
    }
}
