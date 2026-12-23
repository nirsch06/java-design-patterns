package org.example.decorator;

import java.util.List;

import org.example.logging.OperationLogger;
import org.example.math.MathOperations;

/**
 * <b>Decorator</b> pattern.
 *
 * <p>Wraps any {@link MathOperations} implementation and adds automatic logging
 * of every call to the shared {@link OperationLogger} (Singleton), then forwards
 * the call to the wrapped object and returns its result unchanged.
 *
 * <p><b>Problem it solves:</b> we wanted to add a cross-cutting "record every
 * operation" feature without touching {@code BasicMathOperations}. Editing the
 * existing class would violate the Open/Closed Principle. Because this decorator
 * implements the same {@code MathOperations} interface and holds a delegate of
 * the same type, it can be wrapped around <i>any</i> implementation (including
 * the caching decorator) transparently, and callers never notice the difference.
 */
public class LoggingMathOperations implements MathOperations {

    /** The wrapped math service the calls are forwarded to. */
    private final MathOperations delegate;

    /** The shared audit log (Singleton). */
    private final OperationLogger logger = OperationLogger.getInstance();

    /**
     * Wraps the given math service with logging behavior.
     *
     * @param delegate the math implementation to decorate
     */
    public LoggingMathOperations(MathOperations delegate) {
        this.delegate = delegate;
    }

    @Override
    public int add(int a, int b) {
        int result = delegate.add(a, b);
        logger.log("MATH  add(" + a + ", " + b + ") = " + result);
        return result;
    }

    @Override
    public boolean isPrime(int n) {
        boolean result = delegate.isPrime(n);
        logger.log("MATH  isPrime(" + n + ") = " + result);
        return result;
    }

    @Override
    public int factorial(int n) {
        int result = delegate.factorial(n);
        logger.log("MATH  factorial(" + n + ") = " + result);
        return result;
    }

    @Override
    public List<Integer> fibonacciUpTo(int n) {
        List<Integer> result = delegate.fibonacciUpTo(n);
        logger.log("MATH  fibonacciUpTo(" + n + ") = " + result);
        return result;
    }

    @Override
    public double average(int[] arr) {
        double result = delegate.average(arr);
        logger.log("MATH  average(array[" + arr.length + "]) = " + result);
        return result;
    }
}
