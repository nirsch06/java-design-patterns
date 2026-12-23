package org.example.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Default implementation of {@link CollectionOperations}.
 *
 * <p>SOLID notes:
 * <ul>
 *   <li><b>Single Responsibility (SRP):</b> responsible only for processing
 *       collections and analyzing text frequencies.</li>
 * </ul>
 */
public class BasicCollectionOperations implements CollectionOperations {

    @Override
    public Map<Character, Integer> charFrequency(String input) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : input.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        return freq;
    }

    @Override
    public List<Integer> filterEvens(List<Integer> list) {
        List<Integer> evens = new ArrayList<>();
        for (int n : list) {
            if (n % 2 == 0) {
                evens.add(n);
            }
        }
        return evens;
    }

    @Override
    public String mostCommonWord(String text) {
        String[] words = text.toLowerCase().split("\\W+");
        Map<String, Integer> count = new HashMap<>();
        for (String word : words) {
            count.put(word, count.getOrDefault(word, 0) + 1);
        }
        return Collections.max(count.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}
