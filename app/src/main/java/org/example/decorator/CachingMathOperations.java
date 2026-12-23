package org.example.decorator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.example.math.MathOperations;

/**
 * <b>Decorator</b> pattern (a second, functional decorator).
 *
 * <p>Wraps any {@link MathOperations} implementation and adds a real new
 * feature: <b>memoization / caching</b> of the two most expensive operations,
 * {@link #factorial(int)} and {@link #fibonacciUpTo(int)}. The first time a
 * value is requested it is computed by the wrapped delegate and stored; every
 * later request for the same input is answered instantly from the cache.
 *
 * <p><b>Problem it solves:</b> repeated calls with the same argument previously
 * recomputed everything from scratch. Caching improves performance for repeated
 * inputs, and because it is a decorator it can be added on top of
 * {@code BasicMathOperations} without modifying it (Open/Closed Principle) and
 * without changing the returned values (Liskov Substitution).
 *
 * <p>The cheap, stateless operations ({@code add}, {@code isPrime},
 * {@code average}) are simply forwarded without caching. Invalid inputs (e.g. a
 * negative factorial) are forwarded too, so the delegate still throws and the
 * cache is never polluted with error cases.
 */
public class CachingMathOperations implements MathOperations {

    /** The wrapped math service that performs the real computation. */
    private final MathOperations delegate;

    /** Cache of already-computed factorial results, keyed by input. */
    private final Map<Integer, Integer> factorialCache = new HashMap<>();

    /** Cache of already-computed Fibonacci lists, keyed by upper limit. */
    private final Map<Integer, List<Integer>> fibonacciCache = new HashMap<>();

    /**
     * Wraps the given math service with caching behavior.
     *
     * @param delegate the math implementation to decorate
     */
    public CachingMathOperations(MathOperations delegate) {
        this.delegate = delegate;
    }

    @Override
    public int add(int a, int b) {
        return delegate.add(a, b);
    }

    @Override
    public boolean isPrime(int n) {
        return delegate.isPrime(n);
    }

    @Override
    public int factorial(int n) {
        // computeIfAbsent runs the delegate only on a cache miss.
        return factorialCache.computeIfAbsent(n, delegate::factorial);
    }

    @Override
    public List<Integer> fibonacciUpTo(int n) {
        return fibonacciCache.computeIfAbsent(n, delegate::fibonacciUpTo);
    }

    @Override
    public double average(int[] arr) {
        return delegate.average(arr);
    }
}
