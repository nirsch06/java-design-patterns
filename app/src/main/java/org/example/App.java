package org.example;

import java.util.List;
import java.util.Map;

import org.example.collections.CollectionOperations;
import org.example.factory.OperationsFactory;
import org.example.logging.OperationLogger;
import org.example.math.MathOperations;
import org.example.text.TextOperations;

/**
 * {@code App} is a thin <b>Facade</b> over the operation services.
 *
 * <p>Originally this class held every method (math, text and collection logic)
 * as static utilities, which violated the Single Responsibility Principle and
 * made the class hard to extend or test in isolation. The behavior is now split
 * into focused, single-responsibility services that each implement a small
 * interface:
 * <ul>
 *   <li>{@link MathOperations} - numerical operations</li>
 *   <li>{@link TextOperations} - string operations</li>
 *   <li>{@link CollectionOperations} - data-processing operations</li>
 * </ul>
 *
 * <p>SOLID notes:
 * <ul>
 *   <li><b>SRP:</b> {@code App} only coordinates/delegates; each concern lives
 *       in its own class.</li>
 *   <li><b>OCP:</b> behavior can be extended by supplying new implementations of
 *       the interfaces without modifying existing classes.</li>
 *   <li><b>DIP:</b> {@code App} holds references typed as interfaces, not
 *       concrete classes.</li>
 * </ul>
 *
 * <p>The public static methods are kept for backward compatibility so existing
 * client code and unit tests continue to work unchanged.
 *
 * <p><b>Design patterns:</b> the concrete services are no
 * longer created here with {@code new}. They are obtained from
 * {@link OperationsFactory} (<b>Factory</b>), which returns implementations
 * already wrapped with logging and caching (<b>Decorator</b>); the logging
 * decorators write to the single shared {@link OperationLogger}
 * (<b>Singleton</b>). All of this is transparent - method names, parameters,
 * return values and exceptions are unchanged, so existing callers and tests are
 * unaffected.
 */
public class App {

    /**
     * Shared service instances, referenced through their abstractions (DIP) and
     * built by the {@link OperationsFactory} (Factory), so {@code App} does not
     * know the concrete classes or the decorator wiring.
     */
    private static final MathOperations MATH = OperationsFactory.createMath();
    private static final TextOperations TEXT = OperationsFactory.createText();
    private static final CollectionOperations COLLECTIONS = OperationsFactory.createCollections();

    /** Utility facade: not meant to be instantiated. */
    private App() {
    }

    /**
     * Entry point that demonstrates the available operations.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        System.out.println("=== Math operations ===");
        System.out.println("add(2, 3)        = " + add(2, 3));
        System.out.println("isPrime(7)       = " + isPrime(7));
        System.out.println("factorial(5)     = " + factorial(5));
        System.out.println("fibonacciUpTo(10)= " + fibonacciUpTo(10));
        System.out.println("average([1,2,3]) = " + average(new int[] { 1, 2, 3 }));

        System.out.println();
        System.out.println("=== Text operations ===");
        System.out.println("reverse(\"hello\")          = " + reverse("hello"));
        System.out.println("isPalindrome(\"racecar\")   = " + isPalindrome("racecar"));
        System.out.println("isAnagram(\"listen\",\"silent\") = " + isAnagram("listen", "silent"));

        System.out.println();
        System.out.println("=== Collection operations ===");
        System.out.println("charFrequency(\"hello\")  = " + charFrequency("hello"));
        System.out.println("filterEvens([1..6])     = " + filterEvens(List.of(1, 2, 3, 4, 5, 6)));
        System.out.println("mostCommonWord(...)     = "
                + mostCommonWord("the quick brown fox the lazy dog the end"));

        // ---- Design-pattern demonstration ----

        System.out.println();
        System.out.println("=== Decorator: caching ===");
        // The caching decorator returns the same value from cache on the 2nd call.
        System.out.println("factorial(10) 1st call = " + factorial(10) + "  (computed)");
        System.out.println("factorial(10) 2nd call = " + factorial(10) + "  (served from cache)");

        System.out.println();
        System.out.println("=== Singleton: operation log ===");
        // Every call above was recorded once, in one shared OperationLogger.
        OperationLogger logger = OperationLogger.getInstance();
        System.out.println("Total operations logged: " + logger.count());
        System.out.println("Full history:");
        for (String entry : logger.getEntries()) {
            System.out.println("   " + entry);
        }
    }

    // ---- Math operations (delegated to MathOperations) ----

    /**
     * Adds two integers.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the sum of {@code a} and {@code b}
     */
    public static int add(int a, int b) {
        return MATH.add(a, b);
    }

    /**
     * Checks if a number is prime.
     *
     * @param n the number to check
     * @return {@code true} if {@code n} is prime, {@code false} otherwise
     */
    public static boolean isPrime(int n) {
        return MATH.isPrime(n);
    }

    /**
     * Calculates the factorial of a number.
     *
     * @param n the number to calculate the factorial for
     * @return the factorial of {@code n}
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public static int factorial(int n) {
        return MATH.factorial(n);
    }

    /**
     * Generates a list of Fibonacci numbers up to a given limit.
     *
     * @param n the inclusive upper limit for Fibonacci numbers
     * @return a list of Fibonacci numbers up to {@code n}
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public static List<Integer> fibonacciUpTo(int n) {
        return MATH.fibonacciUpTo(n);
    }

    /**
     * Calculates the average of an array of integers.
     *
     * @param arr the array of integers
     * @return the average of the integers in the array
     * @throws IllegalArgumentException if the array is empty
     */
    public static double average(int[] arr) {
        return MATH.average(arr);
    }

    // ---- Text operations (delegated to TextOperations) ----

    /**
     * Reverses a given string.
     *
     * @param s the string to reverse
     * @return the reversed string
     */
    public static String reverse(String s) {
        return TEXT.reverse(s);
    }

    /**
     * Checks if a string is a palindrome.
     *
     * @param s the string to check
     * @return {@code true} if {@code s} is a palindrome, {@code false} otherwise
     */
    public static boolean isPalindrome(String s) {
        return TEXT.isPalindrome(s);
    }

    /**
     * Checks if two strings are anagrams of each other.
     *
     * @param s1 the first string
     * @param s2 the second string
     * @return {@code true} if {@code s1} and {@code s2} are anagrams
     */
    public static boolean isAnagram(String s1, String s2) {
        return TEXT.isAnagram(s1, s2);
    }

    // ---- Collection operations (delegated to CollectionOperations) ----

    /**
     * Calculates the frequency of each character in a string.
     *
     * @param input the input string
     * @return a map of each character to its frequency
     */
    public static Map<Character, Integer> charFrequency(String input) {
        return COLLECTIONS.charFrequency(input);
    }

    /**
     * Filters even numbers from a list of integers.
     *
     * @param list the list of integers
     * @return a list containing only the even numbers from {@code list}
     */
    public static List<Integer> filterEvens(List<Integer> list) {
        return COLLECTIONS.filterEvens(list);
    }

    /**
     * Finds the most common word in a given text.
     *
     * @param text the input text
     * @return the most common word in the text
     */
    public static String mostCommonWord(String text) {
        return COLLECTIONS.mostCommonWord(text);
    }
}
