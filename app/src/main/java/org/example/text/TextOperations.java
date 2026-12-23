package org.example.text;

import org.example.core.Operations;

/**
 * Abstraction for string/text operations.
 *
 * <p>SOLID notes:
 * <ul>
 *   <li><b>Interface Segregation (ISP):</b> groups only text-related behavior.</li>
 *   <li><b>Dependency Inversion (DIP):</b> clients depend on this abstraction.</li>
 * </ul>
 *
 * <p>Extends the {@link Operations} marker so the {@code OperationsFactory} can
 * return it through a common type.
 */
public interface TextOperations extends Operations {

    /**
     * Reverses a given string.
     *
     * @param s the string to reverse
     * @return the reversed string
     */
    String reverse(String s);

    /**
     * Checks if a string is a palindrome (ignoring case and non-alphanumerics).
     *
     * @param s the string to check
     * @return {@code true} if {@code s} is a palindrome, {@code false} otherwise
     */
    boolean isPalindrome(String s);

    /**
     * Checks if two strings are anagrams of each other (ignoring case and spaces).
     *
     * @param s1 the first string
     * @param s2 the second string
     * @return {@code true} if {@code s1} and {@code s2} are anagrams
     */
    boolean isAnagram(String s1, String s2);
}
