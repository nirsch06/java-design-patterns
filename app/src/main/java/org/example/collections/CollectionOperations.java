package org.example.collections;

import java.util.List;
import java.util.Map;

import org.example.core.Operations;

/**
 * Abstraction for collection / text-analysis operations.
 *
 * <p>SOLID notes:
 * <ul>
 *   <li><b>Interface Segregation (ISP):</b> groups only data-processing behavior.</li>
 *   <li><b>Dependency Inversion (DIP):</b> clients depend on this abstraction.</li>
 * </ul>
 *
 * <p>Extends the {@link Operations} marker so the {@code OperationsFactory} can
 * return it through a common type.
 */
public interface CollectionOperations extends Operations {

    /**
     * Calculates the frequency of each character in a string.
     *
     * @param input the input string
     * @return a map of each character to the number of times it occurs
     */
    Map<Character, Integer> charFrequency(String input);

    /**
     * Filters even numbers from a list of integers.
     *
     * @param list the list of integers
     * @return a list containing only the even numbers from {@code list}
     */
    List<Integer> filterEvens(List<Integer> list);

    /**
     * Finds the most common word in a given text.
     *
     * @param text the input text
     * @return the most frequently occurring word
     */
    String mostCommonWord(String text);
}
