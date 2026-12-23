package org.example.text;

import java.util.Arrays;

/**
 * Default implementation of {@link TextOperations}.
 *
 * <p>SOLID notes:
 * <ul>
 *   <li><b>Single Responsibility (SRP):</b> handles only string manipulation.</li>
 *   <li><b>Don't Repeat Yourself / cohesion:</b> {@link #isPalindrome(String)}
 *       reuses {@link #reverse(String)} instead of duplicating logic.</li>
 * </ul>
 */
public class BasicTextOperations implements TextOperations {

    @Override
    public String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    @Override
    public boolean isPalindrome(String s) {
        String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return clean.equals(reverse(clean));
    }

    @Override
    public boolean isAnagram(String s1, String s2) {
        char[] a1 = s1.replaceAll("\\s", "").toLowerCase().toCharArray();
        char[] a2 = s2.replaceAll("\\s", "").toLowerCase().toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        return Arrays.equals(a1, a2);
    }
}
