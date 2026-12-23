package org.example.math;

import java.util.List;

import org.example.core.Operations;

/**
 * Abstraction for numerical operations.
 *
 * <p>SOLID notes:
 * <ul>
 *   <li><b>Interface Segregation (ISP):</b> exposes only math-related behavior,
 *       so clients that need math do not depend on string or collection methods.</li>
 *   <li><b>Dependency Inversion (DIP):</b> high-level callers depend on this
 *       abstraction rather than on a concrete implementation.</li>
 * </ul>
 *
 * <p>Extends the {@link Operations} marker so the {@code OperationsFactory} can
 * return it through a common type.
 */
public interface MathOperations extends Operations {

    /**
     * Adds two integers.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the sum of {@code a} and {@code b}
     */
    int add(int a, int b);

    /**
     * Checks if a number is prime.
     *
     * @param n the number to check
     * @return {@code true} if {@code n} is prime, {@code false} otherwise
     */
    boolean isPrime(int n);

    /**
     * Calculates the factorial of a number.
     *
     * @param n the number to calculate the factorial for
     * @return the factorial of {@code n}
     * @throws IllegalArgumentException if {@code n} is negative
     */
    int factorial(int n);

    /**
     * Generates the list of Fibonacci numbers up to a given limit.
     *
     * @param n the inclusive upper limit for Fibonacci numbers
     * @return a list of Fibonacci numbers not exceeding {@code n}
     * @throws IllegalArgumentException if {@code n} is negative
     */
    List<Integer> fibonacciUpTo(int n);

    /**
     * Calculates the average of an array of integers.
     *
     * @param arr the array of integers
     * @return the average of the integers in the array
     * @throws IllegalArgumentException if the array is empty
     */
    double average(int[] arr);
}
